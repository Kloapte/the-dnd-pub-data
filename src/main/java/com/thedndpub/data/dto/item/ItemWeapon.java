package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemWeapon(
        ItemWeaponCategory category,
        List<ItemWeaponDamageEntry> damageEntries,
        ItemWeaponRange range,
        List<ItemPropertyReference> properties,
        List<ItemMasteryReference> masteries,
        ItemReference ammunition,
        Integer shotsBeforeReload,
        List<ItemWeaponSpecialMechanic> specialMechanics,
        ItemCartridgeFeed cartridgeFeed) {
    public ItemWeapon {
        damageEntries = immutable(damageEntries);
        properties = immutable(properties);
        masteries = immutable(masteries);
        specialMechanics = immutable(specialMechanics);
    }

    private static <T> List<T> immutable(List<T> values) {
        return values == null ? List.of() : List.copyOf(values);
    }
}
