package com.franciscgg.pokedex.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@AllArgsConstructor
@Getter
public class Pokemon {
    private final String name;
    private final PokemonForm form;
    private List<String> types;
}
