package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "kind", visible = true)
@JsonSubTypes({
        @JsonSubTypes.Type(value = AttackResolution.class, name = "ATTACK_ROLL"),
        @JsonSubTypes.Type(value = SaveResolution.class, name = "SAVING_THROW")
})
public sealed interface ItemUseResolution permits AttackResolution, SaveResolution {
    String kind();
}
