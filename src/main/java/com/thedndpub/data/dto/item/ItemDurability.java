package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.rule.mechanics.RuleAbilityCheck;

import java.math.BigDecimal;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemDurability(
        BigDecimal hitPoints, Integer armorClass, List<String> damageImmunities, RuleAbilityCheck burstCheck) {
    public ItemDurability {
        damageImmunities = damageImmunities == null ? List.of() : List.copyOf(damageImmunities);
    }
}
