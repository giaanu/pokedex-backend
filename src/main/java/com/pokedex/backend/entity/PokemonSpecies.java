package com.pokedex.backend.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "pokemon_species")
public class PokemonSpecies {

    @Id
    private int id;
    
    private String name;

    private String generation;

    public PokemonSpecies() {}

    public PokemonSpecies(int id, String name, String generation) {

        this.id = id;
        this.name = name;
        this.generation = generation;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getGeneration() { return generation; }

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setGeneration(String generation) { this.generation = generation; }
}
