package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "kind", visible = true)
@JsonSubTypes({
        @JsonSubTypes.Type(value = MinimumWindSpeedDispersal.class, name = "MINIMUM_WIND_SPEED"),
        @JsonSubTypes.Type(value = WindStrengthDispersal.class, name = "WIND_STRENGTH")
})
public sealed interface ItemWindDispersal permits MinimumWindSpeedDispersal, WindStrengthDispersal {
    String kind();
}
