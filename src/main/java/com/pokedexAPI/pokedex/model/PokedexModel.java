package com.pokedexAPI.pokedex.model;

import jakarta.persistence.*;

@Entity
public class PokedexModel {

    @Id
    @Column(name = "id_pokedex")
    private int id;

    @ManyToOne
    @JoinColumn(
            name = "id_treinador",
            nullable = false,
            updatable = false
    )
    private TreinadorModel treinador;

    @ManyToOne
    @JoinColumn(
            name = "pokemon_id",
            nullable = false,
            updatable = false
    )
    private PokemonModel pokemon;


}
