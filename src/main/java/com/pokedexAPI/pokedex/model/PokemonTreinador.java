package com.pokedexAPI.pokedex.model;

import jakarta.persistence.*;

import java.util.ArrayList;

@Entity
@Table(name = "pokemonTreinador")
public class PokemonTreinador {

    @Id
    @Column(name = "id_pokemonTreinador")
    private int id;

    @Column(name = "idTreinador")
    private int idTreinador;

    @Column(name = "apelido")
    private String apelido;

    @Column(name = "vidaAtual")
    private int vidaAtual;


    public PokemonTreinador(int id, int idTreinador, String apelido, int vidaAtual) {
        this.id = id;
        this.idTreinador = idTreinador;
        this.apelido = apelido;
        this.vidaAtual = vidaAtual;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdTreinador() {
        return idTreinador;
    }

    public void setIdTreinador(int idTreinador) {
        this.idTreinador = idTreinador;
    }

    public String getApelido() {
        return apelido;
    }

    public void setApelido(String apelido) {
        this.apelido = apelido;
    }

    public int getVidaAtual() {
        return vidaAtual;
    }

    public void setVidaAtual(int vidaAtual) {
        this.vidaAtual = vidaAtual;
    }
}
