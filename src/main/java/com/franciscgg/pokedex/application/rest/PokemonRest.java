package com.franciscgg.pokedex.application.rest;

import com.franciscgg.pokedex.application.usecase.GetAllPokemonListUseCase;
import com.franciscgg.pokedex.application.usecase.GetPokemonByNameUseCase;
import com.franciscgg.pokedex.domain.Pokemon;
import com.franciscgg.pokedex.infrastructure.dto.PokemonListResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pokemon")
@RequiredArgsConstructor
public class PokemonRest {

    private final GetPokemonByNameUseCase getPokemonByNameUseCase;
    private final GetAllPokemonListUseCase getAllPokemonListUseCase;

    @GetMapping("/{name}" )
    public ResponseEntity<Pokemon> getPokemonByName(@PathVariable String name) {
        Pokemon pokemon = getPokemonByNameUseCase.execute(name);
        return ResponseEntity.ok(pokemon);
    }

    @GetMapping
    public ResponseEntity<PokemonListResponse> getAllPokemonList(@RequestParam(defaultValue = "1025")Integer limit, @RequestParam(defaultValue = "0") Integer offset) {
        PokemonListResponse response = getAllPokemonListUseCase.execute(limit, offset);
        return ResponseEntity.ok(response);
    }
}
