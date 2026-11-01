package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record LightExtraAttackProperty(
        String kind,
        String extraAttackTiming,
        Boolean requiresDifferentLightWeapon,
        Boolean abilityModifierUnlessNegative) implements ItemPropertyMechanic {
}
