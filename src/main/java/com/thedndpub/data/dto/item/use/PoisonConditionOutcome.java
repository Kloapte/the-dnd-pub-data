package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.condition.ConditionReference;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record PoisonConditionOutcome(String kind, String when, ConditionReference condition,
        Double durationMinutes, Double durationHours, ItemDurationDice durationDice,
        List<ItemSecondaryCondition> secondaryConditions, List<ItemEndedByMagic> endsWhenSpellOrSimilarMagic,
        ItemPoisonRepeatSavingThrow repeatSavingThrow)
        implements ItemPoisonSecondaryOutcome {
    public PoisonConditionOutcome {
        secondaryConditions = secondaryConditions == null ? List.of() : List.copyOf(secondaryConditions);
        endsWhenSpellOrSimilarMagic = endsWhenSpellOrSimilarMagic == null
                ? List.of() : List.copyOf(endsWhenSpellOrSimilarMagic);
    }
}
