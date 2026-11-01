package com.thedndpub.data.dto.item.use;

import com.thedndpub.data.dto.item.ItemActivation;

public record FollowingMovement(String kind, ItemActivation activation, String activationMethod,
        Double movementSpeedFeet, String behavior, Double durationHours, Boolean stopsWhenDurationEnds)
        implements ItemUseMechanic {
}
