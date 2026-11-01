package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemAttackLimit(List<String> actions, String maximumAttacks) {
    public ItemAttackLimit {
        actions = actions == null ? List.of() : List.copyOf(actions);
    }
}
