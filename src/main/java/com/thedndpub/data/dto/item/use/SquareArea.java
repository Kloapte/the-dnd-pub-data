package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record SquareArea(String shape, Double sideFeet, Double withinFeet) implements ItemAreaGeometry {
}
