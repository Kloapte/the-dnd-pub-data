package com.thedndpub.data.dto.item.use;

import com.thedndpub.data.dto.condition.ConditionReference;
import com.thedndpub.data.dto.rule.mechanics.RuleTurnTiming;

public record ActionWithConditionTermination(String kind, RuleTurnTiming timing, ConditionReference condition)
        implements ItemOngoingDamageTermination {
}
