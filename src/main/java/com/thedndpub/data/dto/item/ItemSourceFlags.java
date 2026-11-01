package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemSourceFlags(Boolean srd, Boolean srd52, Boolean basicRules, Boolean basicRules2024) {
}
