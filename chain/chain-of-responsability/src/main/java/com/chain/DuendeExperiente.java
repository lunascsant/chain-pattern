package com.chain;

public class DuendeExperiente extends Handler {
    protected boolean podeProcessar(Pedido pedido) { return pedido.dificuldade() <= 50; }
    protected String nome() { return "DuendeExperiente"; }
}
