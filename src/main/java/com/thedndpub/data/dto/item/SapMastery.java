package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record SapMastery(
        String kind,
        String trigger,
        String affectedRoll,
        String direction,
        String duration) implements ItemMasteryMechanic {
}
