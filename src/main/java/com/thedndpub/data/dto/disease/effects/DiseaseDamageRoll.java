package com.thedndpub.data.dto.disease.effects;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record DiseaseDamageRoll(Integer count, Integer die, Integer modifier, List<DiseaseAdditionalDamageDice> additionalDice) {
    public DiseaseDamageRoll {
        additionalDice = additionalDice == null ? List.of() : List.copyOf(additionalDice);
    }
}
