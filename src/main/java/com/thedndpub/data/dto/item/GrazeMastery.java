package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record GrazeMastery(
        String kind,
        String trigger,
        String damage,
        Boolean damageTypeMatchesWeapon,
        Boolean onlyAbilityModifierCanIncrease) implements ItemMasteryMechanic {
}
