package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.item.enums.ItemExternalAttachmentExample;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemExternalAttachmentCapacity(Boolean itemsMayBeStrapped, List<ItemExternalAttachmentExample> examples) {
    public ItemExternalAttachmentCapacity {
        examples = examples == null ? List.of() : List.copyOf(examples);
    }
}
