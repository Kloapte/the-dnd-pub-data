package com.thedndpub.data.dto.item.use;

import com.thedndpub.data.dto.item.ItemReference;

public record RemoveIdentifiedItemEffectTarget(String kind, ItemReference item, String effectToken)
        implements ItemEffectRemovalTarget {
}
