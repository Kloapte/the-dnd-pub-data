package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.math.BigDecimal;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemLightEmission(
        BigDecimal brightFeet,
        BigDecimal dimFeet,
        BigDecimal durationMinutes,
        String shape,
        String mode) {
}
