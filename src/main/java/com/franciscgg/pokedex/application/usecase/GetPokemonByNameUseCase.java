package com.franciscgg.pokedex.application.usecase;

import com.franciscgg.pokedex.application.gateway.PokemonGateway;
import com.franciscgg.pokedex.domain.Pokemon;
import com.franciscgg.pokedex.domain.exception.ExternalApiException;
import com.franciscgg.pokedex.domain.exception.PokemonNotFoundException;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;

@RequiredArgsConstructor
@Getter
@Service
@Slf4j
public class GetPokemonByNameUseCase {

    private final PokemonGateway pokemonGateway;

    public Pokemon execute(String name) {
        log.info("Searching Pokemon: {}", name);
        try {
            Pokemon pokemon = pokemonGateway.getPokemonByName(name);
            log.info("Pokemon captured: {}", name);
            return pokemon;
        }catch (HttpClientErrorException.NotFound ex) {
            log.error("Pokemon '{}' not found in external API", name);
            throw new PokemonNotFoundException(name);
        } catch (HttpClientErrorException ex) {
            log.error("External API error while fetching Pokemon  '{}'", name, ex);
            throw new ExternalApiException(name, ex);
        }
    }
}
