package com.thedndpub.data.dto.item.use;

import com.thedndpub.data.dto.rule.mechanics.RuleSavingThrowValue;

public record SavingThrowDamageRepeat(String kind, RuleSavingThrowValue savingThrow)
        implements OngoingDamageRepeatResolution {
}
