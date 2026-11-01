package com.thedndpub.data.dto.item.use;

import com.thedndpub.data.dto.condition.ConditionReference;

public record RemoveConditionTarget(String kind, ConditionReference condition) implements ItemEffectRemovalTarget {
}
