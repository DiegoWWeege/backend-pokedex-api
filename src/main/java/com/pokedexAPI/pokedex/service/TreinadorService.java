package com.pokedexAPI.pokedex.service;


import com.pokedexAPI.pokedex.database.DataBase;
import com.pokedexAPI.pokedex.model.PokemonModel;
import com.pokedexAPI.pokedex.model.TreinadorModel;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Optional;

public class TreinadorService {

    static PokemonService pokeService = new PokemonService();

    public ArrayList<TreinadorModel> listarTreinadores(){
        return DataBase.verTreinadores();
    }

    public TreinadorModel adicionarTreinador(TreinadorModel treinador){
        if(treinador.getNome().isBlank()){
            return null;
        }
        else{
            DataBase.adicionarTreinador(treinador);
            return treinador;
        }
    }

    public TreinadorModel buscarPorId(Long id){
        if(id <= 0){
            return null;
        }

        return DataBase.buscarTreinadorPorId(id);
    }

    public String capturarPokemon(Long idTreinador, Long idPokemon){
        TreinadorModel treinador = buscarPorId(idTreinador);

        PokemonModel pokemon = pokeService.buscarPorId(idPokemon);

        if(treinador == null){
            return null;
        }

        if(pokemon == null){
            return null;
        }

        return treinador.capturarPokemon(pokemon);
    }

}
