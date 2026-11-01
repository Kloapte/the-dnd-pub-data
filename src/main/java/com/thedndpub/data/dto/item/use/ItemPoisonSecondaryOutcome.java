package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "kind", visible = true)
@JsonSubTypes({
        @JsonSubTypes.Type(value = ConditionalSpeedModifierOutcome.class, name = "CONDITIONAL_SPEED_MODIFIER"),
        @JsonSubTypes.Type(value = PoisonRestrictionOutcome.class, name = "RESTRICTION"),
        @JsonSubTypes.Type(value = PoisonConditionOutcome.class, name = "CONDITION")
})
public sealed interface ItemPoisonSecondaryOutcome extends ItemPoisonOutcome permits ConditionalSpeedModifierOutcome,
        PoisonRestrictionOutcome, PoisonConditionOutcome {
    String kind();
}
