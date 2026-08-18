package com.pokedexAPI.pokedex.controller;

import com.pokedexAPI.pokedex.model.PokemonModel;
import com.pokedexAPI.pokedex.service.PokemonService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/pokedex/pokemon")
public class PokemonController {

    static PokemonService pokemonService = new PokemonService();

    @GetMapping
    public ResponseEntity<ArrayList<PokemonModel>>listarPokemon() {
        return ResponseEntity.ok(pokemonService.listarPokemon());
    }

    @PostMapping
    public ResponseEntity<String>adicionarPokemon(@RequestBody PokemonModel pokemon){
        PokemonModel pokemonAdicionado = pokemonService.adicionarPokemon(pokemon);

        if (pokemonAdicionado == null) {
            return ResponseEntity.badRequest().body("Não foi possível adicionar o pokemon!");
        }
        return  ResponseEntity.ok ("Pokémon: " + pokemon.getNome() + " foi adicionado!");
    }

}
