package com.chain;

public class ElfoArtesao extends Handler {
    protected boolean podeProcessar(Pedido pedido) { return pedido.dificuldade() <= 80; }
    protected String nome() { return "ElfoArtesao"; }
}
