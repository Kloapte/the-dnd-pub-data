package com.thedndpub.data.dto.item;

public record AfterItemActivityCondition(ItemConditionalModifierConditionKind kind, String activity)
        implements ItemConditionalModifierWhen {
}
