package com.franciscgg.pokedex.infrastructure.client;

import com.franciscgg.pokedex.infrastructure.dto.PokemonApiResponse;
import com.franciscgg.pokedex.infrastructure.dto.PokemonFormApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@RequiredArgsConstructor
public class PokeApiClient {

    private final RestTemplate restTemplate;

    @Value("${pokeapi.base-url}")
    private String baseUrl;

    public PokemonApiResponse getPokemonByName(String name) {
        return restTemplate.getForObject(
                baseUrl + "/pokemon/" + name,
                PokemonApiResponse.class
        );
    }

    public PokemonFormApiResponse getPokemonForm(String formId) {
        return restTemplate.getForObject(
                baseUrl + "/pokemon-form/" + formId,
                PokemonFormApiResponse.class
        );
    }
}
