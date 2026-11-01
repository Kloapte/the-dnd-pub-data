package com.thedndpub.data.dto.item.use;

public record PoisonRestrictionOutcome(String kind, String restriction, String damageSource)
        implements ItemPoisonSecondaryOutcome {
}
