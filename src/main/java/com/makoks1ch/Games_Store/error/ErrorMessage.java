package com.makoks1ch.Games_Store.error;

public record ErrorMessage(
        Integer code,
        String message,
        String why
) {
}
