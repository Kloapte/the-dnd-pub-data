package com.thedndpub.data.dto.item;

import java.math.BigDecimal;

public record ItemCapacityLimit(ItemReference item, BigDecimal quantity) {
}
