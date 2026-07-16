package com.pokedex.backend.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
@Table(name = "pokemon_type_slot")
public class PokemonTypeSlot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Pokemon pokemon;

    @ManyToOne
    private PokemonType type;

    private int slot;

    public PokemonTypeSlot() {}

    public PokemonTypeSlot(Pokemon pokemon, PokemonType type, int slot){

        this.pokemon = pokemon;
        this.type = type;
        this.slot = slot;
    }

    public Long getId() { return id; }
    public Pokemon getPokemon() { return pokemon; }
    public PokemonType getType() { return type; }
    public int getSlot() { return slot; }

    public void setId(Long id) { this.id = id; }
    public void setPokemon(Pokemon pokemon) { this.pokemon = pokemon; }
    public void setType(PokemonType type ) { this.type = type; }
    public void setSlot(int slot) { this.slot = slot; }

}