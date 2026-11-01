package com.thedndpub.data.dto.item;

import com.thedndpub.data.dto.action.ActionD20RollModifier;

import java.math.BigDecimal;

public record LanceCloseTargetPenalty(String kind, BigDecimal withinFeet, ActionD20RollModifier modifier)
        implements ItemWeaponSpecialMechanic {
}
