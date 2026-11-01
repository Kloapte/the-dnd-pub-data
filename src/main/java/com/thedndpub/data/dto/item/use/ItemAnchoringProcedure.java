package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.thedndpub.data.dto.item.ItemActivation;
import com.thedndpub.data.dto.item.ItemAnchorRelease;
import com.thedndpub.data.dto.item.ItemAnchorRestrictions;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemAnchoringProcedure(
        String kind,
        ItemActivation activation,
        String anchorPoint,
        ItemAnchorRestrictions restrictions,
        ItemAnchorRelease release) implements ItemUseMechanic {
}
