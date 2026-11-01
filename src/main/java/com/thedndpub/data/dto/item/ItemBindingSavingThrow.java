package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.action.ActionDcValue;
import com.thedndpub.data.dto.action.enums.ActionAbility;
import com.thedndpub.data.dto.rule.mechanics.enums.RuleSavingThrowAbilitySelection;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemBindingSavingThrow(
        ItemBindingResolutionKind kind,
        java.util.List<ActionAbility> abilities,
        RuleSavingThrowAbilitySelection abilitySelection,
        ActionDcValue dc,
        Boolean mayChooseToFail,
        Boolean automaticFailureWhenAbilityScoreAbsent) implements ItemBindingResolution {
    public ItemBindingSavingThrow {
        abilities = abilities == null ? java.util.List.of() : java.util.List.copyOf(abilities);
    }
}
