package com.pokedexAPI.pokedex.controller;

import com.pokedexAPI.pokedex.model.PokemonModel;
import com.pokedexAPI.pokedex.service.PokemonService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@Tag(
        name = "Pokedex / Pokemon",
        description = "Endpoints para listar e adicionar pokemon, "
)
/**
 * Controller responsável pelos endpoints relacionados aos pokemon
 *
 * <p> Esta classe disponibiliza operações HTTP para listar,
 * cadastrar, atualizar e realizar metodos de pokemon</p>
 *
 * @author diego e gabriel
 * @since 1.0
 */
@RestController
@RequestMapping("/api/pokedex/pokemon")
public class PokemonController {


    static PokemonService pokemonService = new PokemonService();

    @Operation (
            summary = "lista de pokemon",
            description = "retorna todos os pokemon cadastrados"
    )
    @ApiResponses ({
            @ApiResponse (
                    responseCode = "200",
                    description = "Pokemon enontrados"
            ),
            @ApiResponse (
                    responseCode = "400",
                    description = "dados invalidos"
                    )}
    )
    /**
     * Lista todos os pokemons cadastrados
     *
     * <p>Retorna todos os pokemons cadastrados no sistema</p>
     * @return resposta HTTP da lista de pokemons
     */
    @GetMapping
    public ResponseEntity<ArrayList<PokemonModel>>listarPokemon() {
        return ResponseEntity.ok(pokemonService.listarPokemon());
    }

    @Operation(
            summary = "cadastrar pokemon",
            description = "cadastra um pokemon com todos os seus atributos"
    )
    @ApiResponses({
            @ApiResponse (
                    responseCode = "201",
                    description = "pokemon criado com sucesso"
            ),
            @ApiResponse (
                    responseCode = "400",
                    description = "dados inválidos"
            )
    })
    /**
     * adiciona um pokemon
     *
     * <p>cria um pokemon com os atributos informados</p>
     * @return resposta HTTP com o novo pokemon adicionado
     */
    @PostMapping
    public ResponseEntity<String>adicionarPokemon(@RequestBody PokemonModel pokemon){
        PokemonModel pokemonAdicionado = pokemonService.adicionarPokemon(pokemon);

        if (pokemonAdicionado == null) {
            return ResponseEntity.badRequest().body("Não foi possível adicionar o pokemon!");
        }
        return  ResponseEntity.ok ("Pokémon: " + pokemon.getNome() + " foi adicionado!");
    }
}
