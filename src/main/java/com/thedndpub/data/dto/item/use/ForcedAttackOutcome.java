package com.thedndpub.data.dto.item.use;

import com.thedndpub.data.dto.condition.ConditionReference;

public record ForcedAttackOutcome(String kind, ConditionReference condition, String action,
        String targetSelection, String noEligibleTarget) implements ItemPoisonOutcome {
}
