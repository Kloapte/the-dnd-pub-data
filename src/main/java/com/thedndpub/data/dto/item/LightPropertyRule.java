package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record LightPropertyRule(String kind, ItemReference ruleReference) implements ItemPropertyMechanic {
}
