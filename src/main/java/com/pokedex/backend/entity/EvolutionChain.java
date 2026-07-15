package com.pokedex.backend.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "evolution_chain")
public class EvolutionChain {

    @Id
    private int id;

    public EvolutionChain() {}

    public EvolutionChain(int id) {
        this.id = id;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
}
