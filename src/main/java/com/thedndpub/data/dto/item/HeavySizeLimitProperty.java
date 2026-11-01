package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record HeavySizeLimitProperty(String kind, List<String> affectedSizes, Boolean attackDisadvantage)
        implements ItemPropertyMechanic {
    public HeavySizeLimitProperty {
        affectedSizes = affectedSizes == null ? List.of() : List.copyOf(affectedSizes);
    }
}
