package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemConditionalModifier(
        ItemConditionalModifierKind kind,
        ItemConditionalModifierValue modifier,
        ItemConditionalModifierScope appliesTo,
        ItemConditionalModifierWhen when,
        ItemModifierDuration duration,
        ItemModifierDurationDice durationDice,
        Integer uses,
        ItemActivation activation) {
}
