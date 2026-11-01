package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.rule.mechanics.RuleSavingThrowValue;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record SaveResolution(String kind, RuleSavingThrowValue savingThrow, List<ItemDelivery> deliveries)
        implements ItemUseResolution {
    public SaveResolution {
        deliveries = deliveries == null ? List.of() : List.copyOf(deliveries);
    }
}
