package com.thedndpub.data.dto.item.use;

import com.thedndpub.data.dto.item.use.enums.ItemUseTarget;

public record ItemDelivery(String kind, Double rangeFeet, ItemUseTarget target) {
}
