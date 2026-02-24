package com.lims.controller;

import com.lims.dto.RawTestInput;
import com.lims.dto.ReportResult;
import com.lims.service.DripIrrigationBeltRuleEngine;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/projects/drip-irrigation-belt")
public class RuleEngineController {

    private final DripIrrigationBeltRuleEngine ruleEngine;

    public RuleEngineController(DripIrrigationBeltRuleEngine ruleEngine) {
        this.ruleEngine = ruleEngine;
    }

    @PostMapping("/evaluate")
    public ReportResult evaluate(@Valid @RequestBody RawTestInput input) {
        return ruleEngine.evaluate(input);
    }
}
