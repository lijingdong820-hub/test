package com.lims.dto;

import java.util.List;

public record ReportResult(
        String sampleCode,
        String finalJudgement,
        List<JudgementItem> items
) {
}
