package com.thedndpub.data.dto.item.use;

public record EnvironmentalTermination(String kind, String state) implements ItemOngoingDamageTermination {
}
