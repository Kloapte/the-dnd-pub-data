package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.action.enums.ActionAbility;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemToolMechanics(
        ActionAbility ability,
        List<ItemToolActivity> activities,
        List<ItemToolProficiencyBenefit> proficiencyBenefits) {
    public ItemToolMechanics {
        activities = immutable(activities);
        proficiencyBenefits = immutable(proficiencyBenefits);
    }

    private static <T> List<T> immutable(List<T> values) {
        return values == null ? List.of() : List.copyOf(values);
    }
}
