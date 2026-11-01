package com.thedndpub.data.dto.item.use;

public record MinimumWindSpeedDispersal(String kind, Double minimumWindMph, Double rounds)
        implements ItemWindDispersal {
}
