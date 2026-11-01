package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "kind", visible = true)
@JsonSubTypes({
        @JsonSubTypes.Type(value = OnQualifyingDamage.class, name = "ON_QUALIFYING_DAMAGE"),
        @JsonSubTypes.Type(value = PoisonApplicationSave.class, name = "SAVING_THROW")
})
public sealed interface PoisonApplicationResolution permits OnQualifyingDamage, PoisonApplicationSave {
    String kind();
}
