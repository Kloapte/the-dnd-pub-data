package com.thedndpub.data.dto.item;

public record UserUsingItemCondition(ItemConditionalModifierConditionKind kind)
        implements ItemConditionalModifierWhen {
}
