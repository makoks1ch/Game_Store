package com.makoks1ch.Games_Store.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;

public record UserGetAllByResponse(
        String name,
        BigDecimal price,
        String dlc,
        LocalDate releaseDate,
        Long pegiRating
) {
}
