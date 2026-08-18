package com.pokedexAPI.pokedex.database;

import com.pokedexAPI.pokedex.model.PokemonModel;
import com.pokedexAPI.pokedex.model.TreinadorModel;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Objects;

public class DataBase {

    public static ArrayList<TreinadorModel> treinadores = new ArrayList<>();

    static Long contadorTreinador = 1L;
    static Long contadorPokemon = 1L;

    public static ArrayList<PokemonModel> pokemonList = new ArrayList<>();

    public static void adicionarTreinador(TreinadorModel treinador){
        treinador.setId(contadorTreinador++);

        treinadores.add(treinador);
    }

    public static void adicionarPokemon (PokemonModel pokemon) {


        pokemon.setId(contadorPokemon++);

        pokemonList.add(pokemon);

        ArrayList<PokemonModel> pokemonnssss = pokemonList;
    }

    public static ArrayList<PokemonModel> verPokemon() {
        return pokemonList;
    }

    public static ArrayList<TreinadorModel> verTreinadores(){
        return treinadores;
    }

    public static TreinadorModel buscarTreinadorPorId(Long id){
        for(TreinadorModel t : treinadores){
            if(Objects.equals(t.getId(), id)){
                return t;
            }
        }

        return null;
    }

    public static PokemonModel buscarPokemonPorId(Long id){
        for(PokemonModel p : pokemonList){
            if(Objects.equals(p.getId(), id)){
                return p;
            }
        }

        return null;
    }
}
