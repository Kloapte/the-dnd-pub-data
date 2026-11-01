package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.action.ActionReference;
import com.thedndpub.data.dto.rule.mechanics.RuleAbilityCheck;
import com.thedndpub.data.dto.rule.mechanics.RuleTurnTiming;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record AbilityCheckTermination(String kind, RuleTurnTiming timing, RuleAbilityCheck check,
        ActionReference action) implements ItemOngoingDamageTermination {
}
