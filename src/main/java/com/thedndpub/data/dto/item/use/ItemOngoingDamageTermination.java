package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "kind", visible = true)
@JsonSubTypes({
        @JsonSubTypes.Type(value = AbilityCheckTermination.class, name = "ABILITY_CHECK"),
        @JsonSubTypes.Type(value = ActionWithConditionTermination.class, name = "ACTION_WITH_CONDITION"),
        @JsonSubTypes.Type(value = EnvironmentalTermination.class, name = "ENVIRONMENTAL"),
        @JsonSubTypes.Type(value = SuccessfulSavesTermination.class, name = "SUCCESSFUL_SAVES"),
        @JsonSubTypes.Type(value = SuppressionActionsTermination.class, name = "SUPPRESSION_ACTIONS")
})
public sealed interface ItemOngoingDamageTermination permits AbilityCheckTermination,
        ActionWithConditionTermination, EnvironmentalTermination, SuccessfulSavesTermination,
        SuppressionActionsTermination {
    String kind();
}
