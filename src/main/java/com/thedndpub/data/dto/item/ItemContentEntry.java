package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

import java.math.BigDecimal;

@JsonTypeInfo(use = JsonTypeInfo.Id.DEDUCTION)
@JsonSubTypes({
        @JsonSubTypes.Type(value = ReferencedItemContent.class),
        @JsonSubTypes.Type(value = NamedItemContent.class),
        @JsonSubTypes.Type(value = SourceItemGroupContent.class)
})
public sealed interface ItemContentEntry permits ReferencedItemContent, NamedItemContent, SourceItemGroupContent {
    BigDecimal quantity();
}
