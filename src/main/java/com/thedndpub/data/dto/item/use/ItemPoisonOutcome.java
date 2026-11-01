package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "kind", visible = true)
@JsonSubTypes({
        @JsonSubTypes.Type(value = PoisonDamageOutcome.class, name = "DAMAGE"),
        @JsonSubTypes.Type(value = ConditionalSpeedModifierOutcome.class, name = "CONDITIONAL_SPEED_MODIFIER"),
        @JsonSubTypes.Type(value = PoisonRestrictionOutcome.class, name = "RESTRICTION"),
        @JsonSubTypes.Type(value = PoisonConditionOutcome.class, name = "CONDITION"),
        @JsonSubTypes.Type(value = ConditionLevelGainOutcome.class, name = "CONDITION_LEVEL_GAIN"),
        @JsonSubTypes.Type(value = ForcedAttackOutcome.class, name = "FORCED_ATTACK"),
        @JsonSubTypes.Type(value = TruthRestrictionOutcome.class, name = "TRUTH_RESTRICTION"),
        @JsonSubTypes.Type(value = TransformationOutcome.class, name = "TRANSFORMATION")
})
public sealed interface ItemPoisonOutcome permits PoisonDamageOutcome, ItemPoisonSecondaryOutcome,
        ConditionLevelGainOutcome, ForcedAttackOutcome, TruthRestrictionOutcome, TransformationOutcome {
    String kind();
}
