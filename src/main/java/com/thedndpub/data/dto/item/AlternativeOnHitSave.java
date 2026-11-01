package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.rule.mechanics.RuleSavingThrowValue;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record AlternativeOnHitSave(
        String kind,
        String trigger,
        Boolean replacesDamage,
        RuleSavingThrowValue savingThrow,
        ItemConditionOutcome failureOutcome) implements ItemWeaponSpecialMechanic {
}
