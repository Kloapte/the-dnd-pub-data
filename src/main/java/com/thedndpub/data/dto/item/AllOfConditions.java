package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record AllOfConditions(ItemConditionalModifierConditionKind kind, List<ItemConditionalModifierWhen> conditions)
        implements ItemConditionalModifierWhen {
    public AllOfConditions {
        conditions = conditions == null ? List.of() : List.copyOf(conditions);
    }
}
