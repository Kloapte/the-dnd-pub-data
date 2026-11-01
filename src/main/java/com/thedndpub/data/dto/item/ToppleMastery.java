package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ToppleMastery(
        String kind,
        String trigger,
        ItemMasterySavingThrow savingThrow,
        ItemReference failureCondition) implements ItemMasteryMechanic {
}
