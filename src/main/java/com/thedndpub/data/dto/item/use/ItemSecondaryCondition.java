package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.condition.ConditionReference;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemSecondaryCondition(ConditionReference condition, ConditionReference whileCondition,
        Integer minimumFailureMargin, List<String> endsWhen) {
    public ItemSecondaryCondition {
        endsWhen = endsWhen == null ? List.of() : List.copyOf(endsWhen);
    }
}
