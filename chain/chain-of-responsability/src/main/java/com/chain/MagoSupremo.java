package com.chain;

public class MagoSupremo extends Handler {
    protected boolean podeProcessar(Pedido pedido) { return pedido.dificuldade() <= 100; }
    protected String nome() { return "MagoSupremo"; }
}
