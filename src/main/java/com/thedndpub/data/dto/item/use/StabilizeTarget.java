package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.condition.ConditionReference;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record StabilizeTarget(Integer hitPoints, ConditionReference condition) {
}
