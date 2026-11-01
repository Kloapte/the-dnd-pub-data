package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record TransformationOutcome(String kind, String when, String formSelection, String duration,
        ItemTransformationEnding ending) implements ItemPoisonOutcome {
}
