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
import java.util.List;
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
     * @return resposta HTTP com o resultado da captura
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
    @Operation(
            summary = "retorna pokedex",
            description = "retorna a pokedex do treinador por id"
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
     * retorna a pokedex do treinador
     *
     * <p> retorna a pokedex completa com todos os pokemon ja capturados
     * pelo treinador </p>
     *
     * @param id id para identificar treinador
     * @return resposta HTTP com a pokedex do treinador
     */
    @GetMapping("/{id}/pokedex")
    public ResponseEntity<ArrayList<PokemonModel>> listarPokemonsDaPokedexDoTreinador(@PathVariable Long id){
        ArrayList<PokemonModel> pokemon = service.listarPokemonsDaPokedexDoTreinador(id);
        if (pokemon == null) {
            return ResponseEntity.badRequest().body(null);
        }
        return ResponseEntity.ok(pokemon);
    }

    @Operation(
            summary = "retorna pokemon armazenados",
            description = "retorna a lista de pokemons armazenados do treinador por id"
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
     * retorna os pokemon armazenados do treinador
     *
     * <p> retorna a lista completa com todos os pokemon armazenados
     * do treinador </p>
     *
     * @param id id para identificar treinador
     * @return resposta HTTP com a lista de pokemons do treinador
     */
    @GetMapping("/{id}/pokemonArmazenados")
    public ResponseEntity<ArrayList<PokemonModel>> listarPokemonArmazenadosDoTreinador (@PathVariable Long id){
        ArrayList<PokemonModel> pokemon = service.listarPokemonArmazenadosDoTreinador(id);
        if (pokemon == null) {
            return ResponseEntity.badRequest().body(null);
        }
        return ResponseEntity.ok(pokemon);
    }

    @Operation(
            summary = "retorna equipe",
            description = "retorna a equipe do treinador por id"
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
     * retorna a equipe do treinador
     *
     * <p> retorna a equipe completa com todos os pokemon da equipe
     * do treinador </p>
     *
     * @param id id para identificar treinador
     * @return resposta HTTP com a equipe do treinador
     */
    @GetMapping("/{id}/equipe")
    public ResponseEntity<ArrayList<PokemonModel>> listarPokemonDaEquipeDoTreinador (@PathVariable Long id) {
        ArrayList<PokemonModel> pokemon = service.listarPokemonDaEquipeDoTreinador(id);
        if (pokemon == null) {
            return ResponseEntity.badRequest().body(null);
        }
        return ResponseEntity.ok(pokemon);
    }

    @Operation (
            summary = "Envia pokemon para armazem por id",
            description = "envia um pokemon identificado pelo id para o armazem do treinador"
    )
    @ApiResponses ({
            @ApiResponse (
                    responseCode = "200",
                    description = "ação efetuada"
            ),
            @ApiResponse (
                    responseCode = "404",
                    description = "ação efetuada"
            )
    })
    /**
     * envia um pokemon para o armazem do treinador
     *
     * <p>envia um pokemon baseado em seu id para o armazem do
     * treinador, tambem baseado em seu id</p>
     *
     * @param id id utilizado para identificar treinador
     * @param idpokemon id utilizado para identificar pokemon
     * @return resposta HTTP com resultado da requisição
     */
    @PutMapping("/{id}/enviarParaArmazem/{idPokemon}")
    public ResponseEntity<String> enviarPokemonParaArmazem(@PathVariable Long id, @PathVariable Long idPokemon){
        String mensagem = service.enviarPokemonParaArmazem(id, idPokemon);

        if(mensagem == null){
            return ResponseEntity.badRequest().body("Pokémon não está no time!");
        }

        return ResponseEntity.ok(mensagem);
    }

    @Operation(
            summary = "adiciona pokemon ao time",
            description = "emvia um pokemon identificado pelo id para o time do treinador"
    )
    @ApiResponses ({
            @ApiResponse (
                    responseCode = "200",
                    description = "ação efetuada"
            ),
            @ApiResponse (
                    responseCode = "404",
                    description = "ação não efetuada"
            )
    })
    /**
     * envia um pokemon para a equipe do treinador
     *
     * <p>envia um pokemon baseado em seu id para a equipe do
     * treinador, tambem baseado em seu id</p>
     *
     * @param id id utilizado para identificar treinador
     * @param idpokemon id utilizado para identificar pokemon
     * @return resposta HTTP com resultado da requisição
     */
    @PutMapping("/{id}/adicionarAoTime/{idPokemon}")
    public ResponseEntity<String> adicionarPokemonAoTime(@PathVariable Long id, @PathVariable Long idPokemon){
        String mensagem = service.adicionarPokemonAoTime(id, idPokemon);

        if(mensagem == null){
            return ResponseEntity.badRequest().body("Pokémon não encontrado no armazém!");
        }

        return ResponseEntity.ok(mensagem);
    }

    @Operation (
            summary = "batalha com treinador",
            description = "realiza uma batalha entre treinadores (pelo id deles)"
    )
    @ApiResponses ({
            @ApiResponse (
                    responseCode = "200",
                    description = "Ação efetuada"
            ),
            @ApiResponse (
                    responseCode = "404",
                    description = "ação não efetuada"
            )
    })
    /**
     * realiza uma batalha entre treinadores
     *
     * <p>realiza uma batalha entre treinadores (pelo id deles)</p>
     *
     * @param id id utilizado para identificar treinador
     * @param id id utilizado para identificar oponente
     * @return resposta HTTP com o resultado da batalha
     */
    @PutMapping("/{id}/batalhar/{idOponente}")
    public ResponseEntity<String> batalharTreinador(@PathVariable Long id, @PathVariable Long idOponente){
        return ResponseEntity.ok(service.realizarBatalha(id, idOponente));
    }

}
