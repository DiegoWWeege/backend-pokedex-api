package com.pokedexAPI.pokedex.service;


import com.pokedexAPI.pokedex.database.DataBase;
import com.pokedexAPI.pokedex.model.PokemonModel;
import com.pokedexAPI.pokedex.model.TreinadorModel;

import java.util.ArrayList;

public class TreinadorService {

    static PokemonService pokeService = new PokemonService();

    public ArrayList<TreinadorModel> listarTreinadores(){
        return DataBase.verTreinadores();
    }

    public TreinadorModel adicionarTreinador(TreinadorModel treinador){
        ArrayList<PokemonModel> arrayVazia = new ArrayList<>();

        if(treinador.getNome().isBlank()){
            return null;
        }

        if(treinador.getPokemonArmazenados() == null){
            treinador.setPokemonArmazenados(arrayVazia);
        }

        if(treinador.getPokemonEquipados() == null){
            treinador.setPokemonEquipados(arrayVazia);
        }

        if(treinador.getPokedex() == null){
            treinador.setPokedex(arrayVazia);
        }

        DataBase.adicionarTreinador(treinador);
        return treinador;
    }

    public TreinadorModel buscarPorId(Long id){
        if(id <= 0){
            return null;
        }

        return DataBase.buscarTreinadorPorId(id);
    }

    public String capturarPokemon(Long idTreinador, Long idPokemon){
        TreinadorModel treinador = buscarPorId(idTreinador);

        ArrayList<PokemonModel> pokemonssssssssss = treinador.getPokedex();

        PokemonModel pokemon = pokeService.buscarPorId(idPokemon);

        if(treinador == null){
            return null;
        }

        if(pokemon == null){
            return null;
        }

        ArrayList<PokemonModel> pokemonssss = treinador.getPokedex();

        return treinador.capturarPokemon(pokemon);
    }

}
