package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.item.ItemActivation;
import com.thedndpub.data.dto.condition.ConditionReference;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record StabilizeUse(String kind, ItemActivation activation, StabilizeTarget target, Integer usesConsumed,
        Boolean withoutMedicineCheck) implements ItemUseMechanic {
}
