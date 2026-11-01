package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemTransformationEnding(List<String> notEndedBySpellNames, String restoresOriginalFormBy) {
    public ItemTransformationEnding {
        notEndedBySpellNames = notEndedBySpellNames == null ? List.of() : List.copyOf(notEndedBySpellNames);
    }
}
