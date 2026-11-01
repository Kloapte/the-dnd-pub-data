package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.rule.mechanics.RuleDamageRollValue;
import com.thedndpub.data.dto.rule.mechanics.RuleSavingThrowValue;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemPoisonRepeatSavingThrow(String timing, RuleSavingThrowValue savingThrow, Boolean endOnSuccess,
        RuleDamageRollValue damageOnFailure) {
}
