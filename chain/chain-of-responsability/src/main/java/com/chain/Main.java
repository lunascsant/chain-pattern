package com.chain;

public class Main {
    public static void main(String[] args) {
        Handler cadeia = new DuendeBasico()
                .proximo(new DuendeExperiente()
                .proximo(new ElfoArtesao()
                .proximo(new MagoSupremo())));

        int[] dificuldades = {5, 20, 21, 50, 51, 80, 81, 95};
        for (int d : dificuldades) {
            Pedido p = new Pedido(d, "Pedido " + d);
            ProcessamentoResultado r = cadeia.processar(p);
            System.out.println(r.handler() + ": " + r.mensagem());
        }
    }
}