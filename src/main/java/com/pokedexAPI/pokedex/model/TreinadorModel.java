package com.pokedexAPI.pokedex.model;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Objects;

public class TreinadorModel {

    private Long id;
    private String nome;
    private ArrayList<PokemonModel> pokemonEquipados;
    private ArrayList<PokemonModel> pokedex;
    private ArrayList<PokemonModel> pokemonArmazenados;

    public TreinadorModel() {
    }

    public TreinadorModel(Long id, String nome, ArrayList<PokemonModel> pokemon, ArrayList<PokemonModel> pokedex, ArrayList<PokemonModel> pokemonArmazenados) {
        this.id = id;
        this.nome = nome;
        this.pokemonEquipados = pokemon;
        this.pokedex = pokedex;
        this.pokemonArmazenados = pokemonArmazenados;
    }

    public TreinadorModel(String nome, ArrayList<PokemonModel> pokemon, ArrayList<PokemonModel> pokedex, ArrayList<PokemonModel> pokemonArmazenados) {
        this.nome = nome;
        this.pokemonEquipados = pokemon;
        this.pokedex = pokedex;
        this.pokemonArmazenados = pokemonArmazenados;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public ArrayList<PokemonModel> getPokedex() {
        return pokedex;
    }

    public void setPokedex(ArrayList<PokemonModel> pokedex) {
        this.pokedex = pokedex;
    }

    public ArrayList<PokemonModel> getPokemonEquipados() {
        return pokemonEquipados;
    }

    public void setPokemonEquipados(ArrayList<PokemonModel> pokemon) {
        this.pokemonEquipados = pokemon;
    }

    public ArrayList<PokemonModel> getPokemonArmazenados() {
        return pokemonArmazenados;
    }

    public void setPokemonArmazenados(ArrayList<PokemonModel> pokemonArmazenados) {
        this.pokemonArmazenados = pokemonArmazenados;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String capturarPokemon(PokemonModel pokemon){

        if(pokemon == null){
           return "Pokémon não pode ser capturado!";
        }
        else{


            ArrayList<PokemonModel> lista1 = pokedex;

            ArrayList<PokemonModel> lista2 = pokemonArmazenados;

            ArrayList<PokemonModel> lista3 = pokemonEquipados;


            if(pokemonEquipados.size() < 6) {
                pokemonEquipados.add(pokemon);
            }

            if(pokemonEquipados.size() == 6){
                pokemonArmazenados.add(pokemon);
            }

            if(!pokedex.contains(pokemon)){
                pokedex.add(pokemon);
            }

            ArrayList<PokemonModel> lista4 = pokedex;

            ArrayList<PokemonModel> lista5 = pokemonArmazenados;

            ArrayList<PokemonModel> lista6 = pokemonEquipados;

            return "Pokémon adicionado com sucesso!";
        }
    }

    void usarItem(){}

    void trocarPokemon(){}

    void andar(){}

    void registrarNaPokedex(){}

    void eviarParaPc(){}

    void retirarDoPc(){}
}
