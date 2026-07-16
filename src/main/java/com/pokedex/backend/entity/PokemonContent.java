package com.pokedex.backend.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.GenerationType;

@Entity
@Table(name = "pokemon_content")
public class PokemonContent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private PokemonSpecies species;

    private String source;
    private String language;
    private String text;

    public PokemonContent() {}

    public PokemonContent(PokemonSpecies species, String source, String language, String text){

        this.species = species;
        this.source = source;
        this.language = language;
        this.text = text;
    }

    public Long getId() { return id; }
    public PokemonSpecies getSpecies() { return species; }
    public String getSource() { return source; }
    public String getLanguage() { return language; }
    public String getText() { return text; }

    public void setId(Long id) { this.id = id; }
    public void setSpecies(PokemonSpecies species) { this.species = species; }
    public void setSource(String source) { this.source = source; }
    public void setLanguage(String language) { this.language = language; }
    public void setText(String text) { this.text = text; }
}
