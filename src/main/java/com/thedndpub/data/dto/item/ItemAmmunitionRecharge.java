package com.thedndpub.data.dto.item;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ItemAmmunitionRecharge(String availability, String requires, Boolean atGmDiscretion) {
}
