package com.pokedexAPI.pokedex.enums;

public enum TipoEnum {

    Fogo(1, "Fogo"),
    Agua(2, "Agua"),
    Terra(3, "Terra"),
    Psiquico(4, "Psiquico"),
    Planta(5, "Planta"),
    Veneno(6, "Veneno"),
    Vento(7, "Vento"),
    Voador(8, "Voador"),
    Eletrico(9, "Eletrico"),
    Lutador(10, "Lutador"),
    Fantasma(11, "Fantasma"),
    Sombrio(12, "Sombrio"),
    Dragao(13, "Dragao"),
    Fada(14, "Fada"),
    Sem_Tipo(15, "Sem Tipo");

    private int codigo;
    private String descricao;

    TipoEnum(int codigo, String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public static TipoEnum fromDesc(String tipo){
        for(TipoEnum tipoEnum : TipoEnum.values()){
            if(tipoEnum.getDescricao().equalsIgnoreCase(tipo)){
                return tipoEnum;
            }
        }

        return null;
    }
}
