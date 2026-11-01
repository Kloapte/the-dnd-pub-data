package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.action.ActionD20RollModifier;
import com.thedndpub.data.dto.condition.ConditionReference;
import com.thedndpub.data.dto.rule.RuleReference;

import java.math.BigDecimal;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemCheckModifier(
        ActionD20RollModifier modifier,
        ItemCheckModifierScope scope,
        List<String> excludesCreatureTypes,
        ConditionReference condition,
        RuleReference appliesTo,
        ItemActivation activation,
        BigDecimal durationMinutes) {
    public ItemCheckModifier {
        excludesCreatureTypes = excludesCreatureTypes == null ? List.of() : List.copyOf(excludesCreatureTypes);
    }
}
