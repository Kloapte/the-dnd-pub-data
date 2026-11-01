package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "kind", visible = true)
@JsonSubTypes({
        @JsonSubTypes.Type(value = TwoHandedProperty.class, name = "TWO_HANDED"),
        @JsonSubTypes.Type(value = AmmunitionProperty.class, name = "AMMUNITION"),
        @JsonSubTypes.Type(value = BurstFireProperty.class, name = "BURST_FIRE"),
        @JsonSubTypes.Type(value = FinesseProperty.class, name = "FINESSE"),
        @JsonSubTypes.Type(value = HeavySizeLimitProperty.class, name = "HEAVY_SIZE_LIMIT"),
        @JsonSubTypes.Type(value = HeavyAbilityThresholdProperty.class, name = "HEAVY_ABILITY_THRESHOLD"),
        @JsonSubTypes.Type(value = LightPropertyRule.class, name = "LIGHT_PROPERTY_RULE"),
        @JsonSubTypes.Type(value = LightExtraAttackProperty.class, name = "LIGHT_EXTRA_ATTACK"),
        @JsonSubTypes.Type(value = LoadingProperty.class, name = "LOADING"),
        @JsonSubTypes.Type(value = ReachProperty.class, name = "REACH"),
        @JsonSubTypes.Type(value = ReloadProperty.class, name = "RELOAD"),
        @JsonSubTypes.Type(value = SpecialProperty.class, name = "SPECIAL"),
        @JsonSubTypes.Type(value = ThrownProperty.class, name = "THROWN"),
        @JsonSubTypes.Type(value = VersatileProperty.class, name = "VERSATILE")
})
public sealed interface ItemPropertyMechanic permits TwoHandedProperty, AmmunitionProperty, BurstFireProperty,
        FinesseProperty, HeavySizeLimitProperty, HeavyAbilityThresholdProperty, LightPropertyRule,
        LightExtraAttackProperty, LoadingProperty, ReachProperty, ReloadProperty, SpecialProperty,
        ThrownProperty, VersatileProperty {
    String kind();
}
