package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.rule.mechanics.RuleTurnTiming;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemAnchorRelease(Boolean requiredToExceedDistance, RuleTurnTiming timing) {
}
