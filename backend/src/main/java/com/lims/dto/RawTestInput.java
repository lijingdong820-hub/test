package com.lims.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record RawTestInput(
        @NotBlank String sampleCode,
        @NotNull BigDecimal nominalInnerDiameter,
        @NotNull BigDecimal measuredInnerDiameter,
        @NotNull BigDecimal nominalWallThickness,
        @NotNull BigDecimal measuredWallThickness,
        @NotNull BigDecimal burstPressureBeforeAging,
        @NotNull BigDecimal burstPressureAfterAging,
        @NotNull BigDecimal flowRateCv,
        @NotNull BigDecimal flowRateDeviation
) {
}
