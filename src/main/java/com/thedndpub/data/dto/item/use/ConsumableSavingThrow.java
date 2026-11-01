package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.rule.mechanics.RuleSavingThrowValue;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ConsumableSavingThrow(String kind, String method, String trigger, RuleSavingThrowValue savingThrow,
        List<ConditionLevelGainOutcome> outcomes, Boolean cumulative) implements ItemUseMechanic {
    public ConsumableSavingThrow {
        outcomes = outcomes == null ? List.of() : List.copyOf(outcomes);
    }
}
