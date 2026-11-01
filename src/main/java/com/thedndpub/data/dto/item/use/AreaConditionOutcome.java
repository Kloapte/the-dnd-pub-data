package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.condition.ConditionReference;
import com.thedndpub.data.dto.rule.mechanics.RuleAbilityCheck;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record AreaConditionOutcome(
        String kind,
        ConditionReference condition,
        String when,
        Double durationMinutes,
        List<String> endsWhen,
        String escapeAction,
        RuleAbilityCheck escapeCheck,
        ItemAreaDissolvedBy dissolvedBy,
        ItemRepeatSavingThrow repeatSavingThrow) implements ItemAreaOutcome {
    public AreaConditionOutcome {
        endsWhen = endsWhen == null ? List.of() : List.copyOf(endsWhen);
    }
}
