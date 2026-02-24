package com.lims.dto;

public record JudgementItem(
        String itemName,
        String requirement,
        String result,
        String judgement
) {
}
