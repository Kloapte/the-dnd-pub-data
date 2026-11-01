package com.thedndpub.data.dto.item.use;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record PoisonApplicationDuration(Integer minutes, Boolean expiresOnFirstDamage) {
}
