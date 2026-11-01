package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.action.enums.ActionAbility;
import com.thedndpub.data.dto.action.enums.ActionRollDirection;
import com.thedndpub.data.dto.action.enums.ActionRollSelection;
import com.thedndpub.data.dto.action.enums.ActionRollType;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemD20RollModifierValue(
        String kind,
        ActionRollType roll,
        ActionRollDirection direction,
        Double amount,
        Integer diceCount,
        ActionRollSelection select,
        Boolean cancelsOpposite,
        Boolean multipleInstancesStack,
        ActionAbility ability) implements ItemConditionalModifierValue {
}
