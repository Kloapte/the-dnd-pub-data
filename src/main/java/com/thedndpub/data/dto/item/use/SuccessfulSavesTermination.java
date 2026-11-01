package com.thedndpub.data.dto.item.use;

public record SuccessfulSavesTermination(String kind, Integer successfulSaves)
        implements ItemOngoingDamageTermination {
}
