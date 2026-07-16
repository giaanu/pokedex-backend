package com.pokedex.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "evolution_step")
public class EvolutionStep {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private EvolutionChain chain;

    @ManyToOne
    private PokemonSpecies species;

    @ManyToOne
    private PokemonSpecies evolvesFrom;

    @Column(name = "evolution_trigger")
    private String trigger;

    private Integer minLevel;

    private String item;

    public EvolutionStep() {}

    public EvolutionStep(EvolutionChain chain, PokemonSpecies species, PokemonSpecies evolvesFrom, String trigger, Integer minLevel, String item) {

        this.chain = chain;
        this.species = species;
        this.evolvesFrom = evolvesFrom;
        this.trigger = trigger;
        this.minLevel = minLevel;
        this.item = item;
    }

    public Long getId() { return id; }
    public EvolutionChain getChain() { return chain; }
    public PokemonSpecies getSpecies() { return species; }
    public PokemonSpecies getEvolvesFrom() { return evolvesFrom; }
    public String getTrigger() { return trigger; }
    public Integer getMinLevel() { return minLevel; }
    public String getItem() { return item; }

    public void setId(Long id) { this.id = id; }
    public void setChain(EvolutionChain chain) { this.chain = chain; }
    public void setSpecies(PokemonSpecies species) { this.species = species; }
    public void setEvolvesFrom(PokemonSpecies evolvesFrom) { this.evolvesFrom = evolvesFrom; }
    public void setTrigger(String trigger) { this.trigger = trigger; }
    public void setMinLevel(Integer minLevel) { this.minLevel = minLevel; }
    public void setItem(String item) { this.item = item; }
}
