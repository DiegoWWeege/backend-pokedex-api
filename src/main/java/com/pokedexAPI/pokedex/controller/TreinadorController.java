package com.pokedexAPI.pokedex.controller;

import com.pokedexAPI.pokedex.database.DataBase;
import com.pokedexAPI.pokedex.model.PokemonModel;
import com.pokedexAPI.pokedex.model.TreinadorModel;
import com.pokedexAPI.pokedex.service.PokemonService;
import com.pokedexAPI.pokedex.service.TreinadorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.ArrayList;
import java.util.Objects;

import static com.pokedexAPI.pokedex.database.DataBase.treinadores;

@Tag(
        name = "Pokedex | Treinador",
        description = "Endpoints para listar e adicionar treinadores, capturar pokémon..."
)
/**
 * Controler responsável pelos endpoints relacionados aos produtos
 *
 * <p> Esta classe disponibiliza operações HTTP para listar,
 * cadastrar, atualizar e realizar métodos de treinador</p>
 *
 * @author Diego e Gabriel
 * @since 1.0
 * */
@RestController
@RequestMapping("/api/pokedex/treinador")
public class TreinadorController {

    static TreinadorService service = new TreinadorService();
    static PokemonService pokeService = new PokemonService();

    @Operation (
            summary = "Lista de treinadores",
            description = "Retorna todos os treinadores cadastrados"
    )
    @ApiResponses({
        @ApiResponse (
                responseCode = "200",
                description = "Treinador encontrado"
        ),
            @ApiResponse (
                    responseCode = "400",
                    description = "Dados inválidos"
            )
    })
    /**
     * Lista todos os treinadores cadastrados
     *
     * <p>Retorna todos  os treinadores cadastrados no sistema</p>
     * @return resposta HTTP da lista de treinadores
     * */
    @GetMapping
    public ResponseEntity<ArrayList<TreinadorModel>> listarTreinadores(){
        return ResponseEntity.ok(service.listarTreinadores());
    }

    @Operation(
            summary = "Cadastra pokemon",
            description = "cadastra um pokemon com todos os seus atributos"
    )
    @ApiResponses({
            @ApiResponse (
                    responseCode = "201",
                    description = "treinador criado com sucesso"
            ),
            @ApiResponse (
                    responseCode = "400",
                    description = "Dados inválidos"
            )
    })
    /**
     * Adiciona um treinador
     *
     * <p>Cria um treinador com os atributos informados</p>
     * @return resposta HTTP com o novo treinador adicionado
     * */
    @PostMapping
    public ResponseEntity<String> adicionarTreinador(@RequestBody TreinadorModel treinador){
        TreinadorModel treinadorAdicionado = service.adicionarTreinador(treinador);

        if(treinadorAdicionado == null){
            return ResponseEntity.badRequest().body("Não foi possível adicionar o treinador!");
        }

        return ResponseEntity.ok("Treinador : " + treinador.getNome() + " adicionado!");
    }

    @Operation(
            summary = "captura por id",
            description = "atribui pokemon a treinador por id"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Ação efetuada"
    )
    @ApiResponse(
            responseCode = "404",
            description = "ação não efetuada"
    )
    /**
     * atribui um pokemon a um treinador
     *
     * <p>atribui um pokemon a um treinador,
     * simulando a ação de capturar</p>
     *
     * @param idTreinador id utilizado para identificar treinador
     * @param idPokemon id utilizado para identificar pokemon a ser capturado
     * @return resposta HTTP
     * */
    @PostMapping("/{idTreinador}/capturar/{idPokemon}")
    public ResponseEntity<String> capturarPokemon(
            @PathVariable Long idTreinador, @PathVariable Long idPokemon){

        String mensagem = service.capturarPokemon(idTreinador, idPokemon);

        if(mensagem == null){
            return ResponseEntity.badRequest().body("Credenciais inválidas!");
        }
        else{
            return ResponseEntity.ok(mensagem);
        }
    }

    @GetMapping("/{id}/pokedex")
    public ResponseEntity<ArrayList<PokemonModel>> listarPokemonsConhecidos(@PathVariable Long id){
        for(TreinadorModel t : treinadores){
            if(Objects.equals(t.getId(), id)) {
                return ResponseEntity.ok(t.getPokedex());
            }
        }

        return null;
    }

}
