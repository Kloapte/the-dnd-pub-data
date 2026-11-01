package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemSourceMetadata(
        String source,
        Integer page,
        ItemSourceFlags flags,
        List<ItemSourceCitation> citations,
        List<ItemReference> reprintedAs) {
    public ItemSourceMetadata {
        citations = citations == null ? List.of() : List.copyOf(citations);
        reprintedAs = reprintedAs == null ? List.of() : List.copyOf(reprintedAs);
    }
}
