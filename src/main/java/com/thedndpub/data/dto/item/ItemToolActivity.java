package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.action.ActionReference;
import com.thedndpub.data.dto.rule.mechanics.RuleAbilityCheck;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemToolActivity(
        String task,
        Integer dc,
        RuleAbilityCheck check,
        ActionReference action,
        Boolean requiresProficiency) {
}
