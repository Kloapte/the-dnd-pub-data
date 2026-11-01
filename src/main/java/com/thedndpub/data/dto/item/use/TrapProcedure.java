package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.item.ItemActivation;
import com.thedndpub.data.dto.rule.mechanics.RuleDamageRollValue;
import com.thedndpub.data.dto.rule.mechanics.RuleSavingThrowValue;
import com.thedndpub.data.dto.rule.mechanics.RuleAbilityCheck;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record TrapProcedure(String kind, ItemActivation activation, String trigger,
        Boolean fixedToImmobileObject, Double tetherLengthFeet, RuleSavingThrowValue savingThrow,
        List<ItemAreaOutcome> outcomes, ItemTrapEscape escape, Boolean assistWithinReach,
        Boolean repeatedEscapeAttemptsAllowed) implements ItemUseMechanic {
    public TrapProcedure {
        outcomes = outcomes == null ? List.of() : List.copyOf(outcomes);
    }
}
