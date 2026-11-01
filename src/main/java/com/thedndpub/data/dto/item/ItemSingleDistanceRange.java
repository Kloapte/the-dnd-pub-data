package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.math.BigDecimal;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemSingleDistanceRange(String kind, BigDecimal distanceFeet) implements ItemWeaponRange {
}
