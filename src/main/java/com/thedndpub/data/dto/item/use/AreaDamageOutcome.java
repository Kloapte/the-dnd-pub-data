package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.rule.mechanics.RuleDamageRollValue;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record AreaDamageOutcome(
        String kind,
        RuleDamageRollValue damage,
        String when,
        String amountOnSuccessfulSave,
        String targetClass) implements ItemAreaOutcome {
}
