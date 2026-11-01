package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemArmor(
        ItemArmorCategory category,
        Integer armorClass,
        Integer minimumStrength,
        Boolean stealthDisadvantage,
        ItemArmorDexterityContribution dexterityContribution) {
}
