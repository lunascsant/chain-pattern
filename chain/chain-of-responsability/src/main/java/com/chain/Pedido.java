package com.chain;

public class Pedido {
    private final int dificuldade;
    private final String descricao;
    public Pedido(int dificuldade, String descricao) {
        this.dificuldade = dificuldade;
        this.descricao = descricao;
    }
    public int dificuldade() { return dificuldade; }
    public String descricao() { return descricao; }
    public Pedido normalizado() {
        int d = dificuldade;
        if (d < 0) d = 0;
        if (d > 100) d = d; // mantém para permitir teste não processado
        return this.dificuldade == d ? this : new Pedido(d, descricao);
    }
}
