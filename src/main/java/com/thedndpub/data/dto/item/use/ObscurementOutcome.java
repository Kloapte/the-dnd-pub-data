package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ObscurementOutcome(String kind, String level, List<ItemWindDispersal> windDispersal,
        Double durationMinutes) implements ItemAreaOutcome {
    public ObscurementOutcome {
        windDispersal = windDispersal == null ? List.of() : List.copyOf(windDispersal);
    }
}
