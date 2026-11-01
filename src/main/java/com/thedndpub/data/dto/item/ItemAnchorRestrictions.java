package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.item.enums.ItemAnchorDistanceScope;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemAnchorRestrictions(
        Integer maximumFallDistanceFeet,
        Integer maximumDistanceFromAnchorFeet,
        ItemAnchorDistanceScope distanceRestrictionScope) {
}
