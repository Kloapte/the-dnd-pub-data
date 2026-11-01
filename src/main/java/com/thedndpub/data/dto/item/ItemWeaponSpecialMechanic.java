package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "kind", visible = true)
@JsonSubTypes({
        @JsonSubTypes.Type(value = BonusActionFollowUp.class, name = "BONUS_ACTION_FOLLOW_UP"),
        @JsonSubTypes.Type(value = AlternateRangedMode.class, name = "ALTERNATE_RANGED_MODE"),
        @JsonSubTypes.Type(value = MeleeModeException.class, name = "MELEE_MODE_EXCEPTION"),
        @JsonSubTypes.Type(value = LanceRestrictions.class, name = "LANCE_RESTRICTIONS"),
        @JsonSubTypes.Type(value = LanceCloseTargetPenalty.class, name = "LANCE_CLOSE_TARGET_PENALTY"),
        @JsonSubTypes.Type(value = NetRestraint.class, name = "NET_RESTRAINT"),
        @JsonSubTypes.Type(value = AlternativeOnHitSave.class, name = "ALTERNATIVE_ON_HIT_SAVE")
})
public sealed interface ItemWeaponSpecialMechanic permits BonusActionFollowUp, AlternateRangedMode,
        MeleeModeException, LanceRestrictions, LanceCloseTargetPenalty, NetRestraint, AlternativeOnHitSave {
    String kind();
}
