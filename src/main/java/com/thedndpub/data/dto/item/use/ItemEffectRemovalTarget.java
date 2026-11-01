package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "kind", visible = true)
@JsonSubTypes({
        @JsonSubTypes.Type(value = RemoveConditionTarget.class, name = "CONDITION"),
        @JsonSubTypes.Type(value = RemoveIdentifiedItemEffectTarget.class, name = "IDENTIFIED_ITEM_EFFECT")
})
public sealed interface ItemEffectRemovalTarget permits RemoveConditionTarget, RemoveIdentifiedItemEffectTarget {
    String kind();
}
