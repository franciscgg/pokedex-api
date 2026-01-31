package com.franciscgg.pokedex.application.usecase;

import com.franciscgg.pokedex.application.gateway.PokemonGateway;
import com.franciscgg.pokedex.domain.Pokemon;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Getter
@Service
public class GetPokemonByNameUseCase {

    private final PokemonGateway pokemonGateway;

    public Pokemon execute(String name) {
        return pokemonGateway.getPokemonByName(name);
    }
}
