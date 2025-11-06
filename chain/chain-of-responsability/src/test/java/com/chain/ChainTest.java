package com.chain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

public class ChainTest {
    private Handler cadeia() {
        return new DuendeBasico().proximo(new DuendeExperiente().proximo(new ElfoArtesao().proximo(new MagoSupremo())));
    }

    @ParameterizedTest
    @CsvSource({
            "0,DuendeBasico,true",
            "5,DuendeBasico,true",
            "20,DuendeBasico,true",
            "21,DuendeExperiente,true",
            "50,DuendeExperiente,true",
            "51,ElfoArtesao,true",
            "80,ElfoArtesao,true",
            "81,MagoSupremo,true",
            "95,MagoSupremo,true",
            "100,MagoSupremo,true"
    })
    @DisplayName("Processa limites e transições de dificuldade")
    void testaLimites(int dificuldade, String esperado, boolean sucesso) {
        Handler c = cadeia();
        ProcessamentoResultado r = c.processar(new Pedido(dificuldade, "Teste"));
        assertEquals(esperado, r.handler());
        assertEquals(sucesso, r.sucesso());
        assertTrue(r.mensagem().contains("Processado"));
    }

    @Test
    @DisplayName("Normaliza dificuldade negativa para 0")
    void negativaNormaliza() {
        Handler c = cadeia();
        ProcessamentoResultado r = c.processar(new Pedido(-10, "Negativo"));
        assertEquals("DuendeBasico", r.handler());
        assertTrue(r.sucesso());
    }

    @Test
    @DisplayName("Dificuldade acima do máximo não processada")
    void acimaDoMaximoFalha() {
        Handler c = cadeia();
        ProcessamentoResultado r = c.processar(new Pedido(150, "Alta"));
        assertEquals("MagoSupremo", r.handler());
        assertFalse(r.sucesso());
        assertTrue(r.mensagem().contains("Não processado"));
    }

    @Test
    @DisplayName("Descricao preservada na mensagem")
    void descricaoPreservada() {
        Handler c = cadeia();
        ProcessamentoResultado r = c.processar(new Pedido(10, "ABC"));
        assertTrue(r.mensagem().contains("ABC"));
    }
}
