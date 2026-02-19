package com.mike.pokedex_api;

public record Pokemon(
    Integer id, 
    String nombre, 
    String tipo, 
    String descripcion
) {}
