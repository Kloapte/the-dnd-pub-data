package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.rule.mechanics.RuleDamageRollValue;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ConsumableDamageOutcome(
        String kind,
        String when,
        RuleDamageRollValue damage,
        List<String> targetKinds) implements ItemConsumableOutcome {
    public ConsumableDamageOutcome {
        targetKinds = targetKinds == null ? List.of() : List.copyOf(targetKinds);
    }
}
