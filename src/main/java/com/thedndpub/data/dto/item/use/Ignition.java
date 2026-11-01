package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.item.ItemActivation;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record Ignition(String kind, ItemActivation activation, List<String> targets, Boolean requiresSunlight,
        Boolean requiresTinder, Double timeToLightOtherFireMinutes) implements ItemUseMechanic {
    public Ignition {
        targets = targets == null ? List.of() : List.copyOf(targets);
    }
}
