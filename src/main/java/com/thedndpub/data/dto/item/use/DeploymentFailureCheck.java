package com.thedndpub.data.dto.item.use;

public record DeploymentFailureCheck(String die, Double whenAltitudeFeet, Integer failOnOrBelow,
        String failureResult) {
}
