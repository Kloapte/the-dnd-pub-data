package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record NetRestraint(
        String kind,
        String restrainedTarget,
        ItemNetEscape escape,
        ItemNetDurability netDurability,
        ItemAttackLimit attackLimit,
        List<String> noEffectTargets,
        Boolean targetCanFreeOtherWithinReach) implements ItemWeaponSpecialMechanic {
    public NetRestraint {
        noEffectTargets = noEffectTargets == null ? List.of() : List.copyOf(noEffectTargets);
    }
}
