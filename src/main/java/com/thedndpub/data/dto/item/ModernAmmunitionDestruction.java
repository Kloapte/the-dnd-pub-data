package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ModernAmmunitionDestruction(String kind, String trigger, String result) implements ItemAmmunitionUse {
}
