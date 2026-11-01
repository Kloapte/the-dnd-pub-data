package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.rule.mechanics.RuleDamageRollValue;
import com.thedndpub.data.dto.rule.mechanics.RuleSavingThrowValue;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record OngoingDamage(String kind, String trigger, RuleSavingThrowValue applicationResolution,
        RuleDamageRollValue initialDamage, RuleDamageRollValue damage, String startsAt,
        ItemOngoingDamageRepeat repeats, List<ItemOngoingDamageTermination> endsWhen,
        List<ItemPoisonSecondaryOutcome> additionalOutcomes, String targetClass)
        implements ItemUseMechanic, ItemConsumableOutcome {
    public OngoingDamage {
        endsWhen = endsWhen == null ? List.of() : List.copyOf(endsWhen);
        additionalOutcomes = additionalOutcomes == null ? List.of() : List.copyOf(additionalOutcomes);
    }
}
