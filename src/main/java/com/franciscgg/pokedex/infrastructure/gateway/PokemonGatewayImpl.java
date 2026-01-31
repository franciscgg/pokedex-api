package com.franciscgg.pokedex.infrastructure.gateway;

import com.franciscgg.pokedex.application.gateway.PokemonGateway;
import com.franciscgg.pokedex.domain.Pokemon;
import com.franciscgg.pokedex.domain.PokemonForm;
import com.franciscgg.pokedex.infrastructure.client.PokeApiClient;
import com.franciscgg.pokedex.infrastructure.dto.PokemonApiResponse;
import com.franciscgg.pokedex.infrastructure.dto.PokemonFormApiResponse;
import com.franciscgg.pokedex.infrastructure.dto.PokemonFormRef;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@RequiredArgsConstructor
@Component
public class PokemonGatewayImpl implements PokemonGateway {

    private final PokeApiClient client;


    @Override
    public Pokemon getPokemonByName(String name) {

        PokemonApiResponse pokemonResponse =
                client.getPokemonByName(name);

        PokemonFormRef formRef = pokemonResponse.forms().stream()
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Form não encontrada"));

        String formId = extractId(formRef.url());

        PokemonFormApiResponse formResponse =
                client.getPokemonForm(formId);

        PokemonForm form = new PokemonForm(
                formResponse.id(),
                formResponse.name()
        );

        List<String> types = formResponse.types()
                .stream()
                .map(t -> t.type().name())
                .toList();

        return new Pokemon(
                pokemonResponse.name(),
                form,
                types
        );
    }

    private String extractId(String url) {
        String[] parts = url.split("/");
        return parts[parts.length - 1].isEmpty()
                ? parts[parts.length - 2]
                : parts[parts.length - 1];
    }

}
