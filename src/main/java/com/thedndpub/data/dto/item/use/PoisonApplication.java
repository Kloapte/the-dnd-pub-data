package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.item.ItemActivation;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record PoisonApplication(
        String kind,
        ItemActivation activation,
        PoisonApplicationCounts application,
        List<String> eligibleDamageTypes,
        PoisonApplicationResolution resolution,
        List<ItemConsumableOutcome> outcomes,
        PoisonApplicationDuration duration) implements ItemUseMechanic {
    public PoisonApplication {
        eligibleDamageTypes = immutable(eligibleDamageTypes);
        outcomes = immutable(outcomes);
    }

    private static <T> List<T> immutable(List<T> values) {
        return values == null ? List.of() : List.copyOf(values);
    }
}
