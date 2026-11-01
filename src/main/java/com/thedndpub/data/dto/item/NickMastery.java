package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record NickMastery(
        String kind,
        String extraAttackPartOf,
        String replaces,
        Boolean oncePerTurn,
        String trigger) implements ItemMasteryMechanic {
}
