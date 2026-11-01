package com.thedndpub.data.dto.item.use;

import com.thedndpub.data.dto.rule.mechanics.RuleDamageRollValue;

public record AreaEventEndOutcome(String itemState, String targetClass, RuleDamageRollValue damage) {
}
