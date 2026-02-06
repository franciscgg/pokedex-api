package com.franciscgg.pokedex.application.gateway;

import com.franciscgg.pokedex.domain.Pokemon;
import com.franciscgg.pokedex.infrastructure.dto.PokemonListResponse;

public interface PokemonGateway {
    Pokemon getPokemonByName(String name);
    PokemonListResponse getAllPokemonList(Integer limit, Integer offset);
}
