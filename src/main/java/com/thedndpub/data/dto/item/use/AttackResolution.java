package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.action.ActionAttackRoll;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record AttackResolution(String kind, ActionAttackRoll attackRoll, List<ItemDelivery> deliveries)
        implements ItemUseResolution {
    public AttackResolution {
        deliveries = immutable(deliveries);
    }

    private static <T> List<T> immutable(List<T> values) {
        return values == null ? List.of() : List.copyOf(values);
    }
}
