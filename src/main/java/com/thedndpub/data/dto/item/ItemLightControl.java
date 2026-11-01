package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.action.ActionReference;
import com.thedndpub.data.dto.rule.mechanics.RuleTurnTiming;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemLightControl(ItemLightOperation operation, ActionReference action, RuleTurnTiming timing) {
}
