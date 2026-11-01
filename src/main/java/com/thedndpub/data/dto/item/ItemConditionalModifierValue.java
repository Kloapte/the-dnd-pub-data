package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "kind", visible = true)
@JsonSubTypes({
        @JsonSubTypes.Type(value = ItemAutomaticSavingThrowSuccess.class, name = "AUTOMATIC_SUCCESS"),
        @JsonSubTypes.Type(value = ItemD20RollModifierValue.class, name = "D20_ROLL_MODIFIER"),
        @JsonSubTypes.Type(value = ItemMovementSpeedModifier.class, name = "MOVEMENT_SPEED_MODIFIER")
})
public sealed interface ItemConditionalModifierValue
        permits ItemAutomaticSavingThrowSuccess, ItemD20RollModifierValue, ItemMovementSpeedModifier {
    String kind();
}
