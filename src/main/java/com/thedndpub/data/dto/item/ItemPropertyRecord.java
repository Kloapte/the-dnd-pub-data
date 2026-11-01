package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemPropertyRecord(
        String id,
        String name,
        ItemSourceMetadata sourceMetadata,
        ItemPropertyMechanic mechanic,
        List<ItemReference> reprintedAsProperties) {
    private static final Pattern ID = Pattern.compile(
            "^item-property:[a-z0-9]+(?:-[a-z0-9]+)*:[a-z0-9]+(?:-[a-z0-9]+)*$");

    public ItemPropertyRecord {
        Objects.requireNonNull(id, "Item Property id is required");
        if (!ID.matcher(id).matches()) {
            throw new IllegalArgumentException("Invalid Item Property id: " + id);
        }
        Objects.requireNonNull(name, "Item Property name is required");
        Objects.requireNonNull(sourceMetadata, "Item Property sourceMetadata is required");
        Objects.requireNonNull(mechanic, "Item Property mechanic is required");
        reprintedAsProperties = reprintedAsProperties == null ? List.of() : List.copyOf(reprintedAsProperties);
    }
}
