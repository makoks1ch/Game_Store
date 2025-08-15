package com.makoks1ch.Games_Store.error;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GameStoreErrorHandler {

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<ErrorMessage> test(IllegalStateException exception) {

        HttpStatus httpStatus = HttpStatus.NOT_FOUND;
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(
                        new ErrorMessage(httpStatus.value(), httpStatus.name(), "Пользователь не найден")
                );
    }
}
