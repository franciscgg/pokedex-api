package com.franciscgg.pokedex.domain.exception.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {
    POKEMON_NOT_FOUND("POKEMON0001", "Pokemon not found", HttpStatus.NOT_FOUND),
    POKEMON_FORM_NOT_FOUND("POKEMON0002", "Pokemon form not found", HttpStatus.NOT_FOUND),
    EXTERNAL_API_ERROR("API0001", "External API error", HttpStatus.SERVICE_UNAVAILABLE);

    private final String code;
    private final String message;
    private final HttpStatus httpStatus;
}
