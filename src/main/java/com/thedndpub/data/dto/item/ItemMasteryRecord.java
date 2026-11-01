package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.Objects;
import java.util.regex.Pattern;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemMasteryRecord(
        String id, String name, ItemSourceMetadata sourceMetadata, ItemMasteryMechanic mechanic) {
    private static final Pattern ID = Pattern.compile(
            "^item-mastery:[a-z0-9]+(?:-[a-z0-9]+)*:[a-z0-9]+(?:-[a-z0-9]+)*$");

    public ItemMasteryRecord {
        Objects.requireNonNull(id, "Item Mastery id is required");
        if (!ID.matcher(id).matches()) {
            throw new IllegalArgumentException("Invalid Item Mastery id: " + id);
        }
        Objects.requireNonNull(name, "Item Mastery name is required");
        Objects.requireNonNull(sourceMetadata, "Item Mastery sourceMetadata is required");
        Objects.requireNonNull(mechanic, "Item Mastery mechanic is required");
    }
}
