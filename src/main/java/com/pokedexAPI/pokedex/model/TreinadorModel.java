package com.pokedexAPI.pokedex.model;

import jakarta.persistence.*;
import org.springframework.http.ResponseEntity;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Objects;

import static com.pokedexAPI.pokedex.database.DataBase.treinadores;

@Entity
@Table(name="treinadores")
public class TreinadorModel {

    @Id
    @Column(name = "id_treinador")
    private Long id;

    @Column(name = "nome")
    private String nome;

    @ManyToMany
    @JoinTable(
            name = "pokemonEquipados",
            joinColumns = @JoinColumn(name = "pokemon_id"),
            inverseJoinColumns = @JoinColumn(name = "treinador-id")
    )
    private ArrayList<PokemonModel> pokemonEquipados = new ArrayList<>();


    private ArrayList<PokemonModel> pokedex = new ArrayList<>();
    private ArrayList<PokemonModel> pokemonArmazenados = new ArrayList<>();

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

            if(pokemonEquipados.size() < 6) {
                pokemonEquipados.add(pokemon);
            }
            else{
                pokemonArmazenados.add(pokemon);
            }

            if(!pokedex.contains(pokemon)){
                pokedex.add(pokemon);
            }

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
