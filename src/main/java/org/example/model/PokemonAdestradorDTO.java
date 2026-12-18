package org.example.model;

public class PokemonAdestradorDTO {
    private Pokemon pokemon;
    private Adestrador adestrador;

    public PokemonAdestradorDTO() {
    }
    public PokemonAdestradorDTO(Pokemon pokemon, Adestrador adestrador) {
        this.pokemon = pokemon;
        this.adestrador = adestrador;
    }

    public Pokemon getPokemon() {
        return pokemon;
    }

    public void setPokemon(Pokemon pokemon) {
        this.pokemon = pokemon;
    }

    public Adestrador getAdestrador() {
        return adestrador;
    }

    public void setAdestrador(Adestrador adestrador) {
        this.adestrador = adestrador;
    }
}
