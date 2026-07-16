package com.pokedex.backend.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;

@Entity
@Table(name = "pokemon_type")

public class PokemonType {

    @Id
    private int id;
    private String name;

    public PokemonType(){}

    public PokemonType(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() { return id; }
    public String getName() { return name; }

    public void  setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
}