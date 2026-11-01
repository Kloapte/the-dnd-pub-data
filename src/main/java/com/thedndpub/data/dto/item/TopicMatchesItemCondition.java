package com.thedndpub.data.dto.item;

public record TopicMatchesItemCondition(
        ItemConditionalModifierConditionKind kind,
        Boolean requiresConsultation,
        Boolean requiresAccurateNonfiction) implements ItemConditionalModifierWhen {
}
