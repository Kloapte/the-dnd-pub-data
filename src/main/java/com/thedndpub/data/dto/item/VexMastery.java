package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record VexMastery(String kind, String trigger, String affectedTarget, String duration)
        implements ItemMasteryMechanic {
}
