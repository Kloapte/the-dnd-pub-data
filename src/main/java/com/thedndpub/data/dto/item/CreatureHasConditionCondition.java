package com.thedndpub.data.dto.item;

import com.thedndpub.data.dto.condition.ConditionReference;

public record CreatureHasConditionCondition(ItemConditionalModifierConditionKind kind, ConditionReference condition)
        implements ItemConditionalModifierWhen {
}
