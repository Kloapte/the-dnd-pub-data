package com.thedndpub.data.dto.item.use;

import com.thedndpub.data.dto.condition.ConditionReference;

public record ConditionalSpeedModifierOutcome(String kind, ConditionReference condition, Double speedMultiplier)
        implements ItemPoisonSecondaryOutcome {
}
