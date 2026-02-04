package com.franciscgg.pokedex.domain.exception;

import com.franciscgg.pokedex.domain.exception.enums.ErrorCode;
import lombok.Getter;

@Getter
public class PokemonFormNotFoundException extends DomainException {

    private final ErrorCode errorCode = ErrorCode.POKEMON_FORM_NOT_FOUND;

    public PokemonFormNotFoundException(String formId) {
        super(String.format("%s: %s", ErrorCode.POKEMON_FORM_NOT_FOUND.getMessage(), formId));
    }
}
