package com.thedndpub.data.dto.item;

public record BonusActionFollowUp(String kind, String trigger, String timing, String cost)
        implements ItemWeaponSpecialMechanic {
}
