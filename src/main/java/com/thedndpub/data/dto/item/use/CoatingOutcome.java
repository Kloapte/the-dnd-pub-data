package com.thedndpub.data.dto.item.use;

import com.thedndpub.data.dto.rule.mechanics.RuleDamageRollValue;

public record CoatingOutcome(String kind, String trigger, RuleDamageRollValue damage,
        Double durationMinutes, String when) implements ItemConsumableOutcome {
}
