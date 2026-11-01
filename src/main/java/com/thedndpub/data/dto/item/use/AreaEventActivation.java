package com.thedndpub.data.dto.item.use;

import java.util.List;

public record AreaEventActivation(List<String> method) {
    public AreaEventActivation {
        method = method == null ? List.of() : List.copyOf(method);
    }
}
