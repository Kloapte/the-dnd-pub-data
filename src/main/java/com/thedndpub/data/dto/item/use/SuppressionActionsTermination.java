package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.rule.mechanics.RuleTurnTiming;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record SuppressionActionsTermination(String kind, RuleTurnTiming timing, String method,
        ItemDamageReduction damageReduction, Integer usesToEnd) implements ItemOngoingDamageTermination {
}
