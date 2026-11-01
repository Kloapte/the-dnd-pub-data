package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemWielderRequirements(
        String minimumCreatureSize,
        String specificCreatureSize,
        List<ItemAbilityScoreRequirement> minimumAbilityScores) {
    public ItemWielderRequirements {
        minimumAbilityScores = minimumAbilityScores == null ? List.of() : List.copyOf(minimumAbilityScores);
    }
}
