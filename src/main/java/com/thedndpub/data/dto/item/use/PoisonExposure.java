package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.rule.mechanics.RuleSavingThrowValue;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record PoisonExposure(String kind, List<String> administrations, RuleSavingThrowValue resolution,
        List<String> automaticSuccessForCreatureTypes, List<ItemPoisonOutcome> outcomes)
        implements ItemUseMechanic {
    public PoisonExposure {
        administrations = copy(administrations);
        automaticSuccessForCreatureTypes = copy(automaticSuccessForCreatureTypes);
        outcomes = outcomes == null ? List.of() : List.copyOf(outcomes);
    }

    private static List<String> copy(List<String> values) {
        return values == null ? List.of() : List.copyOf(values);
    }
}
