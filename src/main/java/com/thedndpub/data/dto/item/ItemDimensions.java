package com.thedndpub.data.dto.item;

import java.math.BigDecimal;

public record ItemDimensions(BigDecimal length, BigDecimal width, BigDecimal height, String unit) {
}
