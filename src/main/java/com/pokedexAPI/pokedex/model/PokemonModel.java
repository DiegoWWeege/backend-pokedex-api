package com.pokedexAPI.pokedex.model;

import com.pokedexAPI.pokedex.enums.TipoEnum;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pokemon")
public class PokemonModel {
    @Id
    @Column(name = "pokemon_id")
    private Long id;
    private String nome;
    private String apelido;
    private String tipo;
    private String tipoSecundario;
    private int nivel;
    private int vidaAtual;
    private int vidaMaxima;
    private int dano;
    private int defesa;
    private double velocidade;
    private String classificacao;

    @ManyToMany(mappedBy = "pokemons")
    private List<TreinadorModel> treinadores = new ArrayList<>();

    public PokemonModel() {
    }

    public PokemonModel(Long id, String nome, String apelido, String tipo, String tipoSecundario, int nivel, int vidaAtual, int vidaMaxima, int dano, int defesa, double velocidade, String classificacao) {
        this.id = id;
        this.nome = nome;
        this.apelido = apelido;
        this.tipo = tipo;
        this.tipoSecundario = tipoSecundario;
        this.nivel = nivel;
        this.vidaAtual = vidaAtual;
        this.vidaMaxima = vidaMaxima;
        this.dano = dano;
        this.defesa = defesa;
        this.velocidade = velocidade;
        this.classificacao = classificacao;
    }

    public PokemonModel(String nome, String apelido, String tipo, String tipoSecundario, int nivel, int vidaAtual, int vidaMaxima, int dano, int defesa, double velocidade, String classificacao) {
        this.nome = nome;
        this.apelido = apelido;
        this.tipo = tipo;
        this.tipoSecundario = tipoSecundario;
        this.nivel = nivel;
        this.vidaAtual = vidaAtual;
        this.vidaMaxima = vidaMaxima;
        this.dano = dano;
        this.defesa = defesa;
        this.velocidade = velocidade;
        this.classificacao = classificacao;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getApelido() {
        return apelido;
    }

    public void setApelido(String apelido) {
        this.apelido = apelido;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getTipoSecundario() {
        return tipoSecundario;
    }

    public void setTipoSecundario(String tipoSecundario) {
        this.tipoSecundario = tipoSecundario;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public int getVidaAtual() {
        return vidaAtual;
    }

    public void setVidaAtual(int vidaAtual) {
        this.vidaAtual = vidaAtual;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    public void setVidaMaxima(int vidaMaxima) {
        this.vidaMaxima = vidaMaxima;
    }

    public int getDano() {
        return dano;
    }

    public void setDano(int dano) {
        this.dano = dano;
    }

    public int getDefesa() {
        return defesa;
    }

    public void setDefesa(int defesa) {
        this.defesa = defesa;
    }

    public double getVelocidade() {
        return velocidade;
    }

    public void setVelocidade(double velocidade) {
        this.velocidade = velocidade;
    }

    public String getClassificacao() {
        return classificacao;
    }

    public void setClassificacao(String classificacao) {
        this.classificacao = classificacao;
    }

    void atacar(){}
    void fugir(){}
    void esquivar(){}
    void desmaiar(){}
    void usarItem(){}
    void evoluir(){}
    void subirDeNivel(){}
}
