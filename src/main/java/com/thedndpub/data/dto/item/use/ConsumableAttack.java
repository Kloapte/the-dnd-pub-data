package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.item.ItemActivation;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ConsumableAttack(
        String kind,
        ItemActivation activation,
        ItemUseResolution resolution,
        List<ItemConsumableOutcome> outcomes,
        List<ItemDelivery> delivery) implements ItemUseMechanic {
    public ConsumableAttack {
        outcomes = outcomes == null ? List.of() : List.copyOf(outcomes);
        delivery = delivery == null ? List.of() : List.copyOf(delivery);
    }
}
