package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.action.enums.ActionAbility;
import com.thedndpub.data.dto.action.enums.ActionRollType;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemConditionalModifierScope(
        ActionRollType roll,
        List<ActionAbility> abilities,
        List<ItemReference> skills,
        ItemConditionalModifierTopic topic,
        ItemConditionalModifierContext context,
        List<ItemReference> diseases,
        ItemMovementScope movement) {
    public ItemConditionalModifierScope {
        abilities = abilities == null ? List.of() : List.copyOf(abilities);
        skills = skills == null ? List.of() : List.copyOf(skills);
        diseases = diseases == null ? List.of() : List.copyOf(diseases);
    }
}
