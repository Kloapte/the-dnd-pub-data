package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "kind", visible = true)
@JsonSubTypes({
        @JsonSubTypes.Type(value = AreaConditionOutcome.class, name = "CONDITION"),
        @JsonSubTypes.Type(value = AreaDamageOutcome.class, name = "DAMAGE"),
        @JsonSubTypes.Type(value = AreaSpeedChangeOutcome.class, name = "SPEED_CHANGE"),
        @JsonSubTypes.Type(value = StopMovementOutcome.class, name = "STOP_MOVEMENT"),
        @JsonSubTypes.Type(value = ObscurementOutcome.class, name = "OBSCUREMENT")
})
public sealed interface ItemAreaOutcome permits AreaConditionOutcome, AreaDamageOutcome,
        AreaSpeedChangeOutcome, StopMovementOutcome, ObscurementOutcome {
    String kind();
}
