package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "kind", visible = true)
@JsonSubTypes({
        @JsonSubTypes.Type(value = ItemNormalAndLongRange.class, name = "NORMAL_AND_LONG"),
        @JsonSubTypes.Type(value = ItemSingleDistanceRange.class, name = "SINGLE_DISTANCE")
})
public sealed interface ItemWeaponRange permits ItemNormalAndLongRange, ItemSingleDistanceRange {
    String kind();
}
