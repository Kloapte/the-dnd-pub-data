package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record BurstFireProperty(
        String kind,
        Integer ammunitionPerUse,
        Integer areaFeet,
        ItemPropertySavingThrow savingThrow,
        String damagePerFailedSave) implements ItemPropertyMechanic {
}
