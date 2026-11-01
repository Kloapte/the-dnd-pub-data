package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.rule.mechanics.RuleAbilityCheck;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemBindingEscape(
        String actionTiming,
        RuleAbilityCheck check,
        Double canBeAttemptedByAnotherWithinFeet,
        Boolean requiresTools,
        RuleAbilityCheck burstCheck,
        RuleAbilityCheck lockPickCheck,
        ItemReference lockPickToolReference) {
}
