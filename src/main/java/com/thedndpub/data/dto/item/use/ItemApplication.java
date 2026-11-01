package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.item.ItemActivation;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemApplication(String kind, ItemActivation activation, String method, Double amount, String unit,
        DamageResistanceOutcome outcome) implements ItemUseMechanic {
}
