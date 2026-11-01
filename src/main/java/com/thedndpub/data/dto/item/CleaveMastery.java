package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record CleaveMastery(
        String kind,
        Integer secondaryTargetRangeFeet,
        Boolean oncePerTurn,
        Boolean abilityModifierUnlessNegative,
        Boolean secondaryTargetMustBeWithinReachOfFirst) implements ItemMasteryMechanic {
}
