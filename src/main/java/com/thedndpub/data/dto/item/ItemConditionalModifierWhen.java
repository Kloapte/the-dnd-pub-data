package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "kind", visible = true)
@JsonSubTypes({
        @JsonSubTypes.Type(value = UserWearingItemCondition.class, name = "USER_WEARING_ITEM"),
        @JsonSubTypes.Type(value = UserInsideItemCondition.class, name = "USER_INSIDE_ITEM"),
        @JsonSubTypes.Type(value = ItemWrappedAroundUserCondition.class, name = "ITEM_WRAPPED_AROUND_USER"),
        @JsonSubTypes.Type(value = ItemIsDryCondition.class, name = "ITEM_IS_DRY"),
        @JsonSubTypes.Type(value = AppropriateEnvironmentCondition.class, name = "APPROPRIATE_ENVIRONMENT"),
        @JsonSubTypes.Type(value = TopicMatchesItemCondition.class, name = "TOPIC_MATCHES_ITEM"),
        @JsonSubTypes.Type(value = CreatureHasConditionCondition.class, name = "CREATURE_HAS_CONDITION"),
        @JsonSubTypes.Type(value = AfterItemActivityCondition.class, name = "AFTER_ITEM_ACTIVITY"),
        @JsonSubTypes.Type(value = AfterItemUseCondition.class, name = "AFTER_ITEM_USE"),
        @JsonSubTypes.Type(value = WornInAppropriateEnvironmentCondition.class, name = "WORN_IN_APPROPRIATE_ENVIRONMENT"),
        @JsonSubTypes.Type(value = WearerStrengthBelowArmorRequirementCondition.class,
                name = "WEARER_STRENGTH_BELOW_ARMOR_REQUIREMENT"),
        @JsonSubTypes.Type(value = UserUsingItemCondition.class, name = "USER_USING_ITEM"),
        @JsonSubTypes.Type(value = AllOfConditions.class, name = "ALL_OF_CONDITIONS")
})
public sealed interface ItemConditionalModifierWhen permits UserWearingItemCondition,
        UserInsideItemCondition, ItemWrappedAroundUserCondition, ItemIsDryCondition, AppropriateEnvironmentCondition,
        TopicMatchesItemCondition, CreatureHasConditionCondition, AfterItemActivityCondition,
        AfterItemUseCondition, WornInAppropriateEnvironmentCondition, WearerStrengthBelowArmorRequirementCondition,
        UserUsingItemCondition, AllOfConditions {
    ItemConditionalModifierConditionKind kind();
}
