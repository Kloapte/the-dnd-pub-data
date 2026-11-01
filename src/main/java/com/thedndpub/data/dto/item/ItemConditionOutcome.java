package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.condition.ConditionReference;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemConditionOutcome(String kind, ConditionReference condition) {
}
