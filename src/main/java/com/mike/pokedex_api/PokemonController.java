package com.mike.pokedex_api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/pokemons")
public class PokemonController {

    private final PokemonService service;

   
    public PokemonController(PokemonService service) {
        this.service = service;
    }

    @GetMapping
    public List<Pokemon> getAll() {
        return service.findAll();
    }

    @GetMapping("/random")
    public Pokemon getRandom() {
        return service.getRandomPokemon();
    }

    @GetMapping("/{id}")
    public Pokemon getById(@PathVariable Integer id) {
        return service.findById(id).orElse(null);
}
}