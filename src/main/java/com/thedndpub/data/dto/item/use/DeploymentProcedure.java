package com.thedndpub.data.dto.item.use;

public record DeploymentProcedure(String kind, String trigger, DeploymentActivation activation,
        Double descentFeetPerRound, Boolean preventsFallingDamage, Boolean wearingRequired,
        DeploymentFailureCheck failureCheck) implements ItemUseMechanic {
}
