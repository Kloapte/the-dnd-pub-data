package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "shape", visible = true)
@JsonSubTypes({
        @JsonSubTypes.Type(value = SquareArea.class, name = "SQUARE"),
        @JsonSubTypes.Type(value = CircleArea.class, name = "CIRCLE")
})
public sealed interface ItemAreaGeometry permits SquareArea, CircleArea {
}
