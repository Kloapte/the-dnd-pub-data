package com.thedndpub.data.dto.item;

import com.thedndpub.data.dto.action.enums.ActionRollType;

public record ItemAutomaticSavingThrowSuccess(String kind, ActionRollType roll)
        implements ItemConditionalModifierValue {
}
