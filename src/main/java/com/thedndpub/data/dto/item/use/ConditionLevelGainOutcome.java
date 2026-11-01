package com.thedndpub.data.dto.item.use;

import com.thedndpub.data.dto.condition.ConditionReference;

public record ConditionLevelGainOutcome(String kind, String when, ConditionReference condition, Integer levelsAdded)
        implements ItemPoisonOutcome {
}
