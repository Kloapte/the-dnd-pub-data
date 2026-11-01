package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.condition.ConditionReference;
import com.thedndpub.data.dto.item.ItemActivation;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ConditionOrEffectRemoval(String kind, String method, ItemActivation activation,
        ItemEffectRemovalTarget removes, String endsAt, ConditionReference targetMustHaveCondition,
        Double conditionMustHaveLastedLessThanMinutes, Boolean consumesItemOnUse, Boolean depletesProperty)
        implements ItemUseMechanic {
}
