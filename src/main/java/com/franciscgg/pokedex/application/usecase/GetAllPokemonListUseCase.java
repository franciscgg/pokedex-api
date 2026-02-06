package com.franciscgg.pokedex.application.usecase;

import com.franciscgg.pokedex.application.gateway.PokemonGateway;
import com.franciscgg.pokedex.infrastructure.dto.PokemonListResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetAllPokemonListUseCase {
    private final PokemonGateway pokemonGateway;

    public PokemonListResponse execute(Integer limit, Integer offset) {
        return pokemonGateway.getAllPokemonList(limit, offset);
    }
}
