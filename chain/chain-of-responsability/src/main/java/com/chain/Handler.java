package com.chain;

public abstract class Handler {
    private Handler next;
    public Handler proximo(Handler h) { this.next = h; return this; }
    public ProcessamentoResultado processar(Pedido pedido) {
        Pedido p = pedido.normalizado();
        if (podeProcessar(p)) {
            return new ProcessamentoResultado(nome(), "Processado: " + p.descricao(), true);
        }
        if (next != null) {
            return next.processar(p);
        }
        return new ProcessamentoResultado(nome(), "Não processado: " + p.descricao(), false);
    }
    protected abstract boolean podeProcessar(Pedido pedido);
    protected abstract String nome();
}
