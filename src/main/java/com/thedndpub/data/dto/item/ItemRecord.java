package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.item.use.ItemUseMechanic;

import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemRecord(
        String id,
        String name,
        ItemSourceMetadata sourceMetadata,
        ItemCategory category,
        String rarity,
        String marketValueRarity,
        List<String> aliases,
        ItemPrice price,
        ItemWeight weight,
        ItemDimensions dimensions,
        ItemWeapon weapon,
        ItemArmor armor,
        ItemReference baseItem,
        List<ItemContentEntry> contents,
        Boolean contentsAtomic,
        ItemCapacity capacity,
        ItemExternalAttachmentCapacity externalAttachmentCapacity,
        List<ItemLightEmission> lightEmissions,
        ItemMount mount,
        String equipmentEra,
        String focusType,
        Boolean poison,
        List<String> poisonAdministration,
        List<ItemReference> specialRuleReferences,
        List<ItemUseMechanic> useMechanics,
        List<ItemEquipmentActivity> equipmentActivities,
        ItemDurability durability,
        ItemWielderRequirements wielderRequirements,
        ItemAttachment attachment,
        ItemArmorClassRule armorClassRule,
        List<ItemSourceSpellMention> sourceSpellMentions,
        ItemLightSource lightSource,
        List<ItemCheckModifier> checkModifiers,
        ItemLimitedUses limitedUses,
        List<ItemSignal> signals,
        ItemBindingProcedure bindingProcedure,
        ItemToolMechanics toolMechanics,
        List<ItemConditionalModifier> conditionalModifiers,
        ItemAmmunitionUse ammunitionUse,
        List<ItemCapacityModifier> capacityModifiers) {
    private static final Pattern ID = Pattern.compile(
            "^item:[a-z0-9]+(?:-[a-z0-9]+)*:[a-z0-9]+(?:-[a-z0-9]+)*$");

    public ItemRecord {
        Objects.requireNonNull(id, "Item id is required");
        if (!ID.matcher(id).matches()) {
            throw new IllegalArgumentException("Invalid Item id: " + id);
        }
        Objects.requireNonNull(name, "Item name is required");
        Objects.requireNonNull(sourceMetadata, "Item sourceMetadata is required");
        Objects.requireNonNull(category, "Item category is required");
        aliases = immutable(aliases);
        lightEmissions = immutable(lightEmissions);
        poisonAdministration = immutable(poisonAdministration);
        specialRuleReferences = immutable(specialRuleReferences);
        useMechanics = immutable(useMechanics);
        equipmentActivities = immutable(equipmentActivities);
        sourceSpellMentions = immutable(sourceSpellMentions);
        checkModifiers = immutable(checkModifiers);
        signals = immutable(signals);
        conditionalModifiers = immutable(conditionalModifiers);
        capacityModifiers = immutable(capacityModifiers);
    }

    private static <T> List<T> immutable(List<T> values) {
        return values == null ? List.of() : List.copyOf(values);
    }
}
