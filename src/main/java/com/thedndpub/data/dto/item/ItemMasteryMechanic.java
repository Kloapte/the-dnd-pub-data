package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "kind", visible = true)
@JsonSubTypes({
        @JsonSubTypes.Type(value = CleaveMastery.class, name = "CLEAVE"),
        @JsonSubTypes.Type(value = GrazeMastery.class, name = "GRAZE"),
        @JsonSubTypes.Type(value = NickMastery.class, name = "NICK"),
        @JsonSubTypes.Type(value = PushMastery.class, name = "PUSH"),
        @JsonSubTypes.Type(value = SapMastery.class, name = "SAP"),
        @JsonSubTypes.Type(value = SlowMastery.class, name = "SLOW"),
        @JsonSubTypes.Type(value = ToppleMastery.class, name = "TOPPLE"),
        @JsonSubTypes.Type(value = VexMastery.class, name = "VEX")
})
public sealed interface ItemMasteryMechanic permits CleaveMastery, GrazeMastery, NickMastery,
        PushMastery, SapMastery, SlowMastery, ToppleMastery, VexMastery {
    String kind();
}
