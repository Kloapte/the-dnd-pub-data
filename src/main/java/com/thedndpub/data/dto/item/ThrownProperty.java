package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ThrownProperty(String kind, Boolean drawAsPartOfAttack, Boolean meleeWeaponUsesMeleeAbility)
        implements ItemPropertyMechanic {
}
