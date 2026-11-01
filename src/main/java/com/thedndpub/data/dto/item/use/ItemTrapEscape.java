package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.rule.mechanics.RuleAbilityCheck;
import com.thedndpub.data.dto.rule.mechanics.RuleDamageRollValue;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemTrapEscape(String actionTiming, RuleAbilityCheck check, Boolean mayFreeAnotherWithinReach,
        RuleDamageRollValue failedCheckDamage) {
}
