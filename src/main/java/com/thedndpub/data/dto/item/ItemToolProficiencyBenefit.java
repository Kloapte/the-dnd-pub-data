package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.action.enums.ActionAbility;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemToolProficiencyBenefit(
        ItemToolProficiencyBenefitKind kind,
        List<ItemReference> skills,
        String context,
        Boolean requiresProficiency,
        List<ActionAbility> abilities) {
    public ItemToolProficiencyBenefit {
        skills = skills == null ? List.of() : List.copyOf(skills);
        abilities = abilities == null ? List.of() : List.copyOf(abilities);
    }
}
