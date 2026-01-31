package com.franciscgg.pokedex.application.gateway;

import com.franciscgg.pokedex.domain.Pokemon;

public interface PokemonGateway {
    Pokemon getPokemonByName(String name);
}
