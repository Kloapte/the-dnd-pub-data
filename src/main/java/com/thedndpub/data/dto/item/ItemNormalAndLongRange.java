package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.math.BigDecimal;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemNormalAndLongRange(String kind, BigDecimal normalFeet, BigDecimal longFeet)
        implements ItemWeaponRange {
}
