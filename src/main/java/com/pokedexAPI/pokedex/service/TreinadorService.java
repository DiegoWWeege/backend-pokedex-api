package com.pokedexAPI.pokedex.service;


import com.pokedexAPI.pokedex.database.DataBase;
import com.pokedexAPI.pokedex.model.PokemonModel;
import com.pokedexAPI.pokedex.model.TreinadorModel;
import org.springframework.http.ResponseEntity;

import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Objects;

import static com.pokedexAPI.pokedex.database.DataBase.treinadores;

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

        PokemonModel pokemon = pokeService.buscarPorId(idPokemon);

        if(treinador == null){
            return null;
        }

        if(pokemon == null){
            return null;
        }

        return treinador.capturarPokemon(pokemon);
    }

    public ArrayList<PokemonModel> listarPokemonsDaPokedexDoTreinador(long id){
        if (id < 0)
        {
            return null;
        }
        return buscarPorId(id).getPokedex();
    }

    public ArrayList<PokemonModel> listarPokemonArmazenadosDoTreinador(long id){
        if (id < 0)
        {
            return null;
        }
        return buscarPorId(id).getPokemonArmazenados();
    }

    public ArrayList<PokemonModel> listarPokemonDaEquipeDoTreinador(long id) {
        if (id < 0)
        {
            return null;
        }
        return buscarPorId(id).getPokemonEquipados();
    }

    public String enviarPokemonParaArmazem(Long id, Long idPokemon) {
        TreinadorModel treinador = buscarPorId(id);

        PokemonModel pokemon = new PokemonModel();

        try {
            pokemon = treinador.getPokemonEquipados()
                    .stream().filter(pokemonModel -> Objects.equals(pokemonModel.getId(), idPokemon))
                    .findFirst()
                    .orElseThrow();
        } catch (NoSuchElementException e) {
            return null;
        }

        treinador.getPokemonEquipados().remove(pokemon);

        treinador.getPokemonArmazenados().add(pokemon);

        return "Pokémon armazenado com sucesso!";
    }

    public String adicionarPokemonAoTime(Long id, Long idPokemon){
        TreinadorModel treinador = buscarPorId(id);

        PokemonModel pokemon = new PokemonModel();

        try {
            pokemon = treinador.getPokemonArmazenados()
                    .stream().filter(pokemonModel -> Objects.equals(pokemonModel.getId(), idPokemon))
                    .findFirst()
                    .orElseThrow();
        } catch (NoSuchElementException e) {
            return null;
        }

        treinador.getPokemonEquipados().add(pokemon);

        treinador.getPokemonArmazenados().remove(pokemon);

        return "Pokémon adicionado ao time com sucesso!";
    }

    public String realizarBatalha(Long idTreinador, Long idOponente){
        TreinadorModel treinador = buscarPorId(idTreinador);

        TreinadorModel oponente = buscarPorId(idOponente);

        ArrayList<PokemonModel> pokemonTreinador = treinador.getPokemonEquipados();

        ArrayList<PokemonModel> pokemonOponente = treinador.getPokemonEquipados();

        ArrayList<PokemonModel> pokemonsDerrotados = new ArrayList<>(pokemonTreinador);

        pokemonsDerrotados.addAll(pokemonTreinador
                .stream()
                .filter(p -> p.getVidaAtual() == 0)
                .findAny()
                .stream()
                .toList());

        pokemonsDerrotados.addAll(pokemonOponente
                .stream()
                .filter(p -> p.getVidaAtual() == 0)
                .findAny()
                .stream()
                .toList());

        if(! pokemonsDerrotados.isEmpty()){
            return "A batalha não pode acontecer! Um ou mais pokémons estão derrotados!";
        }

        int forcaTreinador = 0;

        int forcaOponente = 0;

        for(PokemonModel p: treinador.getPokemonEquipados()){
           forcaTreinador += (int) (p.getVidaMaxima() + p.getDefesa() + p.getDano() + p.getVelocidade());
        }

        for(PokemonModel p : oponente.getPokemonEquipados()){
            forcaOponente += (int) (p.getVidaMaxima() + p.getDefesa() + p.getDano() + p.getVelocidade());
        }

        if(forcaTreinador > forcaOponente){
            for(PokemonModel p : oponente.getPokemonEquipados()){
                p.setVidaAtual(0);
            }

            return "Treinador: " + treinador.getNome() + " venceu!";
        }
        else if(forcaTreinador == forcaOponente){
            for(PokemonModel p : treinador.getPokemonEquipados()){
                p.setVidaAtual(0);
            }

            for(PokemonModel p : oponente.getPokemonEquipados()){
                p.setVidaAtual(0);
            }

            return "A batalha terminou empatada!";
        }
        else{
            for(PokemonModel p : treinador.getPokemonEquipados()){
                p.setVidaAtual(0);
            }

            return "Oponente: " + oponente.getNome() + " venceu!";
        }
    }
}
