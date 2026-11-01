package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemLightSource(ItemLightFuel fuel, List<ItemLightControl> controls) {
    public ItemLightSource {
        controls = controls == null ? List.of() : List.copyOf(controls);
    }
}
