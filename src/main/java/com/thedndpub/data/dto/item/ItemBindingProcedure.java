package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.condition.ConditionReference;
import com.thedndpub.data.dto.action.ActionD20RollModifier;
import com.thedndpub.data.dto.item.use.ItemUseMechanic;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemBindingProcedure(
        String kind,
        ItemActivation activation,
        Double rangeFeet,
        List<ConditionReference> resultConditions,
        ItemBindingEscape escape,
        Boolean fixedAttachmentRequired,
        ItemBindingResolution resolution,
        List<ConditionReference> targetRequirements,
        ConditionReference restrainedCondition,
        Boolean restrainedWhenFixedAttachment,
        ActionD20RollModifier attackModifierWhileBound,
        List<String> noEffectTargetSizes,
        String trigger,
        String appliesConditionOn,
        Boolean conditionWhenFixed,
        String maxTargetSize,
        String automaticallyEscapesTargetSize,
        String targetSize,
        ActionD20RollModifier weaponAttackModifier,
        ItemDurability destroyedBy,
        List<String> targetSizes,
        Boolean restrainedWhenLegsBound) implements ItemUseMechanic {
    public ItemBindingProcedure {
        resultConditions = immutable(resultConditions);
        targetRequirements = immutable(targetRequirements);
        noEffectTargetSizes = immutable(noEffectTargetSizes);
        targetSizes = immutable(targetSizes);
    }

    private static <T> List<T> immutable(List<T> values) {
        return values == null ? List.of() : List.copyOf(values);
    }
}
