package com.pokedex.backend.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "pokemon_species")
public class PokemonSpecies {

    @Id
    private int id;

    private String name;

    private String generation;

    @ManyToOne
    private EvolutionChain evolutionChain;

    public PokemonSpecies() {}

    public PokemonSpecies(int id, String name, String generation, EvolutionChain evolutionChain) {

        this.id = id;
        this.name = name;
        this.generation = generation;
        this.evolutionChain = evolutionChain;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getGeneration() { return generation; }
    public EvolutionChain getEvolutionChain() { return evolutionChain; }

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setGeneration(String generation) { this.generation = generation; }
    public void setEvolutionChain(EvolutionChain evolutionChain) { this.evolutionChain = evolutionChain; }
}
