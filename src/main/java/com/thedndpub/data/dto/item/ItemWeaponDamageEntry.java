package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.rule.mechanics.RuleDamageRollValue;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemWeaponDamageEntry(String usage, RuleDamageRollValue damage) {
}
