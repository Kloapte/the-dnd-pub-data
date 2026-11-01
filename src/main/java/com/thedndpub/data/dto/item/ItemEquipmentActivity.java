package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.rule.mechanics.RuleAbilityCheck;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemEquipmentActivity(
        String kind,
        String activity,
        ItemReference action,
        RuleAbilityCheck check,
        ItemReference checkRule,
        ItemReference proficiencyRule,
        Boolean proficiencyBonusApplied,
        String taskDescription,
        ItemReference toolReference) {
}
