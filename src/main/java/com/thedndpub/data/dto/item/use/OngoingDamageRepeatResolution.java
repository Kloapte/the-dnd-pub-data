package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "kind", visible = true)
@JsonSubTypes({
        @JsonSubTypes.Type(value = AutomaticDamageRepeat.class, name = "AUTOMATIC"),
        @JsonSubTypes.Type(value = SavingThrowDamageRepeat.class, name = "SAVING_THROW")
})
public sealed interface OngoingDamageRepeatResolution permits AutomaticDamageRepeat, SavingThrowDamageRepeat {
    String kind();
}
