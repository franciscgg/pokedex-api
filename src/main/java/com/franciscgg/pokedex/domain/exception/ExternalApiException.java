package com.franciscgg.pokedex.domain.exception;

import com.franciscgg.pokedex.domain.exception.enums.ErrorCode;
import lombok.Getter;

@Getter
public class ExternalApiException extends DomainException {
    private final ErrorCode errorCode = ErrorCode.EXTERNAL_API_ERROR;

    public ExternalApiException(String name, Throwable cause) {
        super(String.format("%s: %s", ErrorCode.EXTERNAL_API_ERROR.getMessage(), name), cause);
    }
}
