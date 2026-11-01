package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum ItemWeaponCategory {
    @JsonProperty("simple") SIMPLE,
    @JsonProperty("martial") MARTIAL
}
