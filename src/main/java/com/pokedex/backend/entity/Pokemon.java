package com.pokedex.backend.entity;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.OneToMany;
import java.util.List;

@Entity
@Table(name = "pokemon")

public class Pokemon {

    @Id
    private int id;

    private String name;

    @Embedded
    private PokemonStats stats;

    @OneToMany(mappedBy = "pokemon")
    private List<PokemonTypeSlot> types;

    @ManyToOne
    private PokemonSpecies species;


    public Pokemon() {}

    public Pokemon(int id, String name, PokemonStats stats, PokemonSpecies species){
        this.id = id;
        this.name = name;
        this.stats = stats;
        this.species = species;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public PokemonStats getStats() { return stats; }
    public List<PokemonTypeSlot> getTypes() { return types; }
    public PokemonSpecies getSpecies() { return species; }

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setStats(PokemonStats stats) { this.stats = stats; }
    public void setTypes(List<PokemonTypeSlot> types) { this.types = types; }
    public void setSpecies(PokemonSpecies species) { this.species = species; }
}