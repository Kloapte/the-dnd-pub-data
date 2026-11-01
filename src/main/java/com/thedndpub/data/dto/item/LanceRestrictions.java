package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record LanceRestrictions(
        String kind,
        Integer handsRequiredWhenUnmounted,
        Boolean mountedException) implements ItemWeaponSpecialMechanic {
}
