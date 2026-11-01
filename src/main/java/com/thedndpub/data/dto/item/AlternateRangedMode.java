package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record AlternateRangedMode(
        String kind, String mode, String weaponCategory, Boolean usesAmmunition, ItemReference ammunition)
        implements ItemWeaponSpecialMechanic {
}
