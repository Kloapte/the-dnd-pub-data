package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "kind", visible = true)
@JsonSubTypes({
        @JsonSubTypes.Type(value = ItemBindingAbilityCheck.class, name = "D20_TEST"),
        @JsonSubTypes.Type(value = ItemBindingSavingThrow.class, name = "SAVING_THROW"),
        @JsonSubTypes.Type(value = ItemBindingAttackRoll.class, name = "ATTACK_ROLL")
})
public sealed interface ItemBindingResolution permits ItemBindingAbilityCheck, ItemBindingSavingThrow,
        ItemBindingAttackRoll {
    ItemBindingResolutionKind kind();
}
