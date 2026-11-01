package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record AreaSpeedChangeOutcome(
        String kind,
        String operation,
        Double feet,
        String duration,
        String when,
        String speedScope) implements ItemAreaOutcome {
}
