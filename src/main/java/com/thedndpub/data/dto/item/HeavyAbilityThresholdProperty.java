package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record HeavyAbilityThresholdProperty(String kind, Integer meleeStrengthMinimum, Integer rangedDexterityMinimum)
        implements ItemPropertyMechanic {
}
