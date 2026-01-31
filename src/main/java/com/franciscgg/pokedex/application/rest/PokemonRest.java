package com.franciscgg.pokedex.application.rest;

import com.franciscgg.pokedex.application.usecase.GetPokemonByNameUseCase;
import com.franciscgg.pokedex.domain.Pokemon;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pokemon")
@RequiredArgsConstructor
public class PokemonRest {

    private final GetPokemonByNameUseCase getPokemonByNameUseCase;

    @GetMapping("/{name}" )
    public ResponseEntity<Pokemon> getPokemonByName(@PathVariable String name) {
        Pokemon pokemon = getPokemonByNameUseCase.execute(name);
        return ResponseEntity.ok(pokemon);
    }

}
