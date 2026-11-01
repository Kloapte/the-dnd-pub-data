package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "trigger", visible = true)
@JsonSubTypes({
        @JsonSubTypes.Type(value = ModernAmmunitionDestruction.class, name = "FIRED_FROM_MODERN_FIREARM"),
        @JsonSubTypes.Type(value = EnergyCellDepletion.class, name = "ENERGY_CELL_DEPLETED")
})
public sealed interface ItemAmmunitionUse permits ModernAmmunitionDestruction, EnergyCellDepletion {
    String kind();
}
