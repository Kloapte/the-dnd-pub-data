package com.thedndpub.data.dto.item;

public record MeleeModeException(String kind, Boolean meleeIgnoresAmmunition) implements ItemWeaponSpecialMechanic {
}
