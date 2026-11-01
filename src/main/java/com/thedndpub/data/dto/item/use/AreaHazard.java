package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.item.ItemActivation;
import com.thedndpub.data.dto.rule.mechanics.RuleSavingThrowValue;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record AreaHazard(
        String kind,
        ItemActivation activation,
        ItemAreaGeometry area,
        String trigger,
        RuleSavingThrowValue savingThrow,
        List<ItemAreaOutcome> outcomes,
        Boolean avoidByMovingAtHalfSpeed,
        Boolean oncePerTurn,
        Double recoveryMinutes,
        Double durationRounds,
        com.thedndpub.data.dto.rule.mechanics.RuleTurnTiming activationTiming,
        Boolean requiresIgnition,
        Boolean firstEntryPerTurn,
        ItemDelivery delivery,
        Double activationDelayRounds,
        Double durationMinutes) implements ItemUseMechanic {
    public AreaHazard {
        outcomes = outcomes == null ? List.of() : List.copyOf(outcomes);
    }
}
