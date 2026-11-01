package com.thedndpub.data.dto.item;

public record ItemWrappedAroundUserCondition(ItemConditionalModifierConditionKind kind)
        implements ItemConditionalModifierWhen {
}
