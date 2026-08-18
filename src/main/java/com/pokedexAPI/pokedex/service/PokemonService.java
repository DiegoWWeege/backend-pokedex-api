package com.pokedexAPI.pokedex.service;

import com.pokedexAPI.pokedex.database.DataBase;
import com.pokedexAPI.pokedex.enums.TipoEnum;
import com.pokedexAPI.pokedex.model.PokemonModel;

import javax.xml.crypto.Data;
import java.util.ArrayList;
import java.util.NoSuchElementException;

public class PokemonService {
    public ArrayList<PokemonModel>listarPokemon(){
        return DataBase.verPokemon();
    }

    public PokemonModel adicionarPokemon(PokemonModel pokemon){
        if(pokemon.getNome().isBlank() || pokemon.getClassificacao() == null ||
        pokemon.getTipo() == null || pokemon.getDano() <= 0 || pokemon.getDefesa() <= 0
        || pokemon.getVelocidade() <= 0 || pokemon.getVidaMaxima() <= 0){
            return null;
        }
        else{

            pokemon.setVidaAtual(pokemon.getVidaMaxima());
            try {
                PokemonModel pokemonModel =
                        DataBase.verPokemon()
                                .stream()
                                .filter(p -> p.getNome().toLowerCase().equals(pokemon.getNome().toLowerCase()))
                                .findFirst()
                                .orElseThrow();
            }
            catch (NoSuchElementException e){

                if(pokemon.getTipoSecundario() == null){
                    pokemon.setTipoSecundario(TipoEnum.Sem_Tipo.getDescricao());
                }

                if(pokemon.getApelido() == null){
                    pokemon.setApelido("Não possui");
                }

                DataBase.adicionarPokemon(pokemon);
                return pokemon;

            }

            return null;
        }
    }

    public PokemonModel buscarPorId(Long id){
        if(id <= 0 ){
            return null;
        }

        return DataBase.buscarPokemonPorId(id);
    }
}
