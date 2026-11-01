package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.thedndpub.data.dto.item.ItemBindingProcedure;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "kind", visible = true)
@JsonSubTypes({
        @JsonSubTypes.Type(value = PoisonApplication.class, name = "POISON_APPLICATION"),
        @JsonSubTypes.Type(value = ConsumableAttack.class, name = "CONSUMABLE_ATTACK"),
        @JsonSubTypes.Type(value = AreaHazard.class, name = "AREA_HAZARD"),
        @JsonSubTypes.Type(value = TrapProcedure.class, name = "TRAP_PROCEDURE"),
        @JsonSubTypes.Type(value = ItemBindingProcedure.class, name = "BINDING_PROCEDURE"),
        @JsonSubTypes.Type(value = Ignition.class, name = "IGNITION"),
        @JsonSubTypes.Type(value = ItemAttackDamage.class, name = "ITEM_ATTACK_DAMAGE"),
        @JsonSubTypes.Type(value = StabilizeUse.class, name = "STABILIZE_USE"),
        @JsonSubTypes.Type(value = OngoingDamage.class, name = "ONGOING_DAMAGE"),
        @JsonSubTypes.Type(value = PoisonExposure.class, name = "POISON_EXPOSURE"),
        @JsonSubTypes.Type(value = ItemApplication.class, name = "ITEM_APPLICATION"),
        @JsonSubTypes.Type(value = FollowingMovement.class, name = "FOLLOWING_MOVEMENT"),
        @JsonSubTypes.Type(value = DeploymentProcedure.class, name = "DEPLOYMENT_PROCEDURE"),
        @JsonSubTypes.Type(value = AreaEvent.class, name = "AREA_EVENT"),
        @JsonSubTypes.Type(value = ConditionOrEffectRemoval.class, name = "CONDITION_OR_EFFECT_REMOVAL"),
        @JsonSubTypes.Type(value = ConsumableSavingThrow.class, name = "CONSUMABLE_SAVING_THROW"),
        @JsonSubTypes.Type(value = ItemAnchoringProcedure.class, name = "ANCHORING_PROCEDURE")
})
public interface ItemUseMechanic {
    String kind();
}
