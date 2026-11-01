package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.action.ActionDcValue;
import com.thedndpub.data.dto.action.enums.ActionAbility;
import com.thedndpub.data.dto.rule.RuleReference;
import com.thedndpub.data.dto.rule.mechanics.RuleComponentApplicability;
import com.thedndpub.data.dto.rule.mechanics.RuleMechanicSubtype;
import com.thedndpub.data.dto.rule.mechanics.RulePassiveScoreConstruction;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemBindingAbilityCheck(
        ItemBindingResolutionKind kind,
        RuleMechanicSubtype subtype,
        List<ActionAbility> abilities,
        RuleReference skill,
        RuleReference tool,
        ActionDcValue dc,
        Boolean passiveScore,
        RulePassiveScoreConstruction passiveScoreConstruction,
        String componentId,
        RuleComponentApplicability appliesWhen) implements ItemBindingResolution {
    public ItemBindingAbilityCheck {
        abilities = abilities == null ? List.of() : List.copyOf(abilities);
    }
}
