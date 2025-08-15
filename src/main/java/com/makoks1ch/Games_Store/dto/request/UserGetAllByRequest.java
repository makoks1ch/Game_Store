package com.makoks1ch.Games_Store.dto.request;

import jakarta.validation.constraints.NotNull;

public record UserGetAllByRequest(
        @NotNull
        Long id
) {
}
