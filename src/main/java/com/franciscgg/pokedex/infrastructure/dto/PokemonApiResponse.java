package com.franciscgg.pokedex.infrastructure.dto;

import java.util.List;

public record PokemonApiResponse(String name, List<PokemonFormRef> forms) {
}
