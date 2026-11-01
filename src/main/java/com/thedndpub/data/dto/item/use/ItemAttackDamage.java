package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.action.ActionAttackRoll;
import com.thedndpub.data.dto.rule.mechanics.RuleDamageRollValue;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemAttackDamage(String kind, String trigger, RuleDamageRollValue damage, String attackKind,
        ActionAttackRoll attackRoll) implements ItemUseMechanic {
}
