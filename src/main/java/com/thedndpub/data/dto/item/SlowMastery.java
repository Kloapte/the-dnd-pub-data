package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record SlowMastery(
        String kind,
        String trigger,
        Integer speedReductionFeet,
        String duration,
        Integer maximumCumulativeReductionFeet) implements ItemMasteryMechanic {
}
