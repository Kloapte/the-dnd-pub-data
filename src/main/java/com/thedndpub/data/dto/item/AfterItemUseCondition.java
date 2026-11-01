package com.thedndpub.data.dto.item;

public record AfterItemUseCondition(ItemConditionalModifierConditionKind kind, ItemUseConsumption consumption)
        implements ItemConditionalModifierWhen {
}
