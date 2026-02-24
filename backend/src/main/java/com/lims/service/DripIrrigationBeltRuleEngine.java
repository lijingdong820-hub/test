package com.lims.service;

import com.lims.dto.JudgementItem;
import com.lims.dto.RawTestInput;
import com.lims.dto.ReportResult;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

@Service
public class DripIrrigationBeltRuleEngine {

    public ReportResult evaluate(RawTestInput input) {
        List<JudgementItem> items = new ArrayList<>();

        BigDecimal innerDiameterDiff = input.measuredInnerDiameter().subtract(input.nominalInnerDiameter());
        boolean innerDiameterPass = within(innerDiameterDiff, new BigDecimal("-0.30"), new BigDecimal("0.30"));
        items.add(new JudgementItem("内径偏差/mm", "±0.3", signed(innerDiameterDiff), pass(innerDiameterPass)));

        BigDecimal wallDiff = input.measuredWallThickness().subtract(input.nominalWallThickness());
        boolean wallPass = within(wallDiff, new BigDecimal("-0.02"), new BigDecimal("0.04"));
        items.add(new JudgementItem("壁厚极限偏差/mm", "-0.02~+0.04", signed(wallDiff), pass(wallPass)));

        BigDecimal dropRate = input.burstPressureBeforeAging()
                .subtract(input.burstPressureAfterAging())
                .divide(input.burstPressureBeforeAging(), 4, RoundingMode.HALF_UP)
                .multiply(new BigDecimal("100"));
        boolean tensilePass = dropRate.compareTo(new BigDecimal("5.0")) <= 0;
        items.add(new JudgementItem("耐拉拔性能-耐爆破压变化率/%", "≤5", dropRate.setScale(2, RoundingMode.HALF_UP).toPlainString(), pass(tensilePass)));

        boolean flowDeviationPass = input.flowRateDeviation().abs().compareTo(new BigDecimal("7.0")) <= 0;
        items.add(new JudgementItem("流量均匀性-平均流量相对偏差/%", "|C|≤7", input.flowRateDeviation().toPlainString(), pass(flowDeviationPass)));

        boolean cvPass = input.flowRateCv().compareTo(new BigDecimal("7.0")) <= 0;
        items.add(new JudgementItem("流量均匀性-变异系数Cv/%", "Cv≤7", input.flowRateCv().toPlainString(), pass(cvPass)));

        boolean finalPass = items.stream().allMatch(i -> "合格".equals(i.judgement()));
        return new ReportResult(input.sampleCode(), finalPass ? "合格" : "不合格", items);
    }

    private boolean within(BigDecimal value, BigDecimal min, BigDecimal max) {
        return value.compareTo(min) >= 0 && value.compareTo(max) <= 0;
    }

    private String pass(boolean pass) {
        return pass ? "合格" : "不合格";
    }

    private String signed(BigDecimal value) {
        if (value.signum() > 0) {
            return "+" + value.stripTrailingZeros().toPlainString();
        }
        return value.stripTrailingZeros().toPlainString();
    }
}
