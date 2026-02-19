package com.mike.pokedex_api;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;

@Service
public class PokemonService {

    private final List<Pokemon> pokedex = new ArrayList<>();

    public PokemonService() {
        
        pokedex.add(new Pokemon(1, "Bulbasaur", "Planta/Veneno", "Este Pokémon nace con una semilla en el lomo."));
        pokedex.add(new Pokemon(4, "Charmander", "Fuego", "Prefiere las cosas calientes. Dicen que cuando llueve le sale vapor de la cola."));
        pokedex.add(new Pokemon(7, "Squirtle", "Agua", "Cuando retrae su largo cuello en el caparazón, dispara agua a una presión increíble."));
        pokedex.add(new Pokemon(25, "Pikachu", "Eléctrico", "Cuando se enfada, este Pokémon descarga la energía que almacena en los mofletes."));
        pokedex.add(new Pokemon(150, "Mewtwo", "Psíquico", "Fue creado por un científico tras años de horribles experimentos de ingeniería genética."));
    }

    public List<Pokemon> findAll() {
        return pokedex;
    }

    public Pokemon getRandomPokemon() {
        return pokedex.get(new Random().nextInt(pokedex.size()));
    }
    
    public Optional<Pokemon> findById(Integer id) {
        return pokedex.stream().filter(p -> p.id().equals(id)).findFirst();
    }
}
