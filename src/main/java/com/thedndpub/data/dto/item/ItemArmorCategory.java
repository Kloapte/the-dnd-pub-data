package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum ItemArmorCategory {
    @JsonProperty("light") LIGHT,
    @JsonProperty("medium") MEDIUM,
    @JsonProperty("heavy") HEAVY,
    @JsonProperty("shield") SHIELD
}
