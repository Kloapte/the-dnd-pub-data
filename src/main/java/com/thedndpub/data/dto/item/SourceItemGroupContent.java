package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.math.BigDecimal;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record SourceItemGroupContent(String kind, String sourceName, String source, BigDecimal quantity)
        implements ItemContentEntry {
}
