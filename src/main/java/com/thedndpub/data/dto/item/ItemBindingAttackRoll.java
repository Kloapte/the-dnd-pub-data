package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.action.ActionAttackBonus;
import com.thedndpub.data.dto.action.enums.ActionAttackForm;
import com.thedndpub.data.dto.action.enums.ActionAttackTarget;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemBindingAttackRoll(
        ItemBindingResolutionKind kind,
        List<ActionAttackForm> forms,
        ActionAttackTarget target,
        Double reachFeet,
        ActionAttackBonus bonus,
        Integer criticalOn,
        Boolean criticalHitAutomaticallyHits) implements ItemBindingResolution {
    public ItemBindingAttackRoll {
        forms = forms == null ? List.of() : List.copyOf(forms);
    }
}
