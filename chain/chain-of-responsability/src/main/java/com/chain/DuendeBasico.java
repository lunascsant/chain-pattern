package com.chain;

public class DuendeBasico extends Handler {
    protected boolean podeProcessar(Pedido pedido) { return pedido.dificuldade() <= 20; }
    protected String nome() { return "DuendeBasico"; }
}
