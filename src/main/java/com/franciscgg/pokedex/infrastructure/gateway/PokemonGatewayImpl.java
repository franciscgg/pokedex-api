package com.franciscgg.pokedex.infrastructure.gateway;

import com.franciscgg.pokedex.application.gateway.PokemonGateway;
import com.franciscgg.pokedex.domain.Pokemon;
import com.franciscgg.pokedex.domain.PokemonForm;
import com.franciscgg.pokedex.domain.exception.PokemonFormNotFoundException;
import com.franciscgg.pokedex.infrastructure.client.PokeApiClient;
import com.franciscgg.pokedex.infrastructure.dto.PokemonApiResponse;
import com.franciscgg.pokedex.infrastructure.dto.PokemonFormApiResponse;
import com.franciscgg.pokedex.infrastructure.dto.PokemonFormRef;
import com.franciscgg.pokedex.infrastructure.dto.PokemonListResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;

import java.util.List;

@RequiredArgsConstructor
@Component
@Slf4j
public class PokemonGatewayImpl implements PokemonGateway {

    private final PokeApiClient client;
    private String extractId(String url) {
        String[] parts = url.split("/"); // separa tudo que tiver com /
        return parts[parts.length - 1].isEmpty() // verifica se a ultima parte é vazia
                ? parts[parts.length - 2] // se for vazia, retorna a penultima parte
                : parts[parts.length - 1]; // se não for vazia, retorna a ultima parte
    }

    @Override
    public PokemonListResponse getAllPokemonList(Integer limit, Integer offset) {
        log.info("Fetching Pokemon list with limit: {} and offset: {}", limit, offset);
        return client.getAllPokemonList(limit, offset);
    }

    @Override
    public Pokemon getPokemonByName(String name) {

        PokemonApiResponse pokemonResponse =
                client.getPokemonByName(name);

        PokemonFormRef formRef = pokemonResponse.forms().stream()
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Form not found"));

        String formId;
        try{
           formId = extractId(formRef.url());
           log.info("Form ID extracted: {}", formId);
        }catch (ArrayIndexOutOfBoundsException | NullPointerException e){
            log.error("Error extracting From ID from URL: {}", formRef.url(), e);
            throw new IllegalArgumentException("Invalid URL: " + formRef.url(), e);
        }

        PokemonFormApiResponse formResponse;
        try{
            formResponse = client.getPokemonForm(formId);
            log.info("Form data retrieved for ID: {}", formId);
        }catch (HttpClientErrorException.NotFound e){
            throw new PokemonFormNotFoundException(formId);
        }

        PokemonForm form = new PokemonForm(
                formResponse.id(),
                formResponse.name()
        );

        List<String> types =types = formResponse.types()
                .stream()
                .map(t -> t.type().name())
                .toList();
        log.info("Types extracted: {}", types);

        return new Pokemon(
                pokemonResponse.name(),
                form,
                types
        );
    }
}
