package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.rule.mechanics.RuleDamageRollValue;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record AreaEvent(String kind, AreaEventActivation activation, AreaEventGeometry area,
        Double durationMinutes, String event, AreaEventEndOutcome endOutcome) implements ItemUseMechanic {
}
