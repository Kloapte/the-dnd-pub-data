package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record FinesseProperty(String kind, List<String> abilityChoice, Boolean sameAbilityForAttackAndDamage)
        implements ItemPropertyMechanic {
    public FinesseProperty {
        abilityChoice = abilityChoice == null ? List.of() : List.copyOf(abilityChoice);
    }
}
