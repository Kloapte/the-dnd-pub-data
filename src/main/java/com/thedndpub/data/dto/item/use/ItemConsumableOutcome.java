package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "kind", visible = true)
@JsonSubTypes({
        @JsonSubTypes.Type(value = ConsumableDamageOutcome.class, name = "DAMAGE"),
        @JsonSubTypes.Type(value = OngoingDamage.class, name = "ONGOING_DAMAGE"),
        @JsonSubTypes.Type(value = CoatingOutcome.class, name = "COATING")
})
public sealed interface ItemConsumableOutcome permits ConsumableDamageOutcome, OngoingDamage, CoatingOutcome {
    String kind();
}
