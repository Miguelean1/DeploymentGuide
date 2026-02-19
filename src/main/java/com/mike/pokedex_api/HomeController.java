package com.mike.pokedex_api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    
    @GetMapping("/")
    public String home() {
        return """
            <div style='text-align:center; font-family: Arial;'>
                <h1>⚡ PokéDex API DAW ⚡</h1>
                <p>Bienvenido a la API de Miguel.</p>
                <p>Endpoints disponibles:</p>
                <ul>
                    <li><a href='/api/pokemons'>/api/pokemons</a> (Ver todos)</li>
                    <li><a href='/api/pokemons/random'>/api/pokemons/random</a> (Pokémon aleatorio)</li>
                </ul>
                <img src='https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/25.png' width='200'>
            </div>
            """;
    }
}
