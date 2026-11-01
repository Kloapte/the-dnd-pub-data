package com.thedndpub.data.dto.item.use;

import com.thedndpub.data.dto.rule.mechanics.RuleSavingThrowValue;

public record PoisonApplicationSave(String kind, RuleSavingThrowValue savingThrow)
        implements PoisonApplicationResolution {
}
