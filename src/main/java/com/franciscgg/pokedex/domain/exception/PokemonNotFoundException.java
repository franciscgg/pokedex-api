package com.franciscgg.pokedex.domain.exception;

import com.franciscgg.pokedex.domain.exception.enums.ErrorCode;
import lombok.Getter;

@Getter
public class PokemonNotFoundException extends DomainException{
    private final ErrorCode errorCode = ErrorCode.POKEMON_NOT_FOUND;

    public PokemonNotFoundException(String name) {
        super(String.format("%s: %s", ErrorCode.POKEMON_NOT_FOUND.getMessage(), name));
    }
}
