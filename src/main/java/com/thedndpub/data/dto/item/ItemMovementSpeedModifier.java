package com.thedndpub.data.dto.item;

public record ItemMovementSpeedModifier(String kind, Integer changeFeet) implements ItemConditionalModifierValue {
}
