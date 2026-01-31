package com.franciscgg.pokedex.infrastructure.dto;

import java.util.List;

public record PokemonFormApiResponse(int id, String name, List<PokmeonType> types) {}
