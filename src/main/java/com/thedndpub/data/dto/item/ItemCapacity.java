package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.math.BigDecimal;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemCapacity(
        Integer creatureCount,
        BigDecimal weightPounds,
        BigDecimal volumeCubicFeet,
        ItemLiquidVolume liquidVolume,
        Boolean weightlessContents,
        List<ItemCapacityLimit> itemLimits) {
    public ItemCapacity {
        itemLimits = itemLimits == null ? List.of() : List.copyOf(itemLimits);
    }
}
