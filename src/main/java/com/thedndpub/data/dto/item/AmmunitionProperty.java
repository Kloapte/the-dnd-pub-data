package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.math.BigDecimal;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record AmmunitionProperty(
        String kind,
        Integer expendedPerAttack,
        Boolean drawingIsPartOfAttack,
        Boolean oneHandedWeaponRequiresFreeHand,
        BigDecimal recoveryFraction,
        List<ItemAmmunitionOutcome> ammunitionOutcomes) implements ItemPropertyMechanic {
    public AmmunitionProperty {
        ammunitionOutcomes = ammunitionOutcomes == null ? List.of() : List.copyOf(ammunitionOutcomes);
    }
}
