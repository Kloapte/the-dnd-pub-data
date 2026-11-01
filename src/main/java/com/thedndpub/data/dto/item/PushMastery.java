package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record PushMastery(
        String kind,
        String trigger,
        Integer maximumDistanceFeet,
        String maximumTargetSize,
        String direction) implements ItemMasteryMechanic {
}
