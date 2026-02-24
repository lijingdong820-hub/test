package com.lims.service;

import com.lims.dto.RawTestInput;
import com.lims.dto.ReportResult;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

class DripIrrigationBeltRuleEngineTest {

    private final DripIrrigationBeltRuleEngine engine = new DripIrrigationBeltRuleEngine();

    @Test
    void shouldPassWhenAllItemsMeetRequirements() {
        RawTestInput input = new RawTestInput(
                "S-001",
                new BigDecimal("16.0"),
                new BigDecimal("16.2"),
                new BigDecimal("0.20"),
                new BigDecimal("0.21"),
                new BigDecimal("4.0"),
                new BigDecimal("3.9"),
                new BigDecimal("5"),
                new BigDecimal("-4")
        );

        ReportResult result = engine.evaluate(input);
        Assertions.assertEquals("合格", result.finalJudgement());
    }
}
