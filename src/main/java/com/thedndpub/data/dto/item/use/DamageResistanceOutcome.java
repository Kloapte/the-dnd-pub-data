package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record DamageResistanceOutcome(String kind, List<String> damageTypes, Double durationHours) {
    public DamageResistanceOutcome {
        damageTypes = damageTypes == null ? List.of() : List.copyOf(damageTypes);
    }
}
