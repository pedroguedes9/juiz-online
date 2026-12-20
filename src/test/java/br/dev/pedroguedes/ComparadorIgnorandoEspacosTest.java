package br.dev.pedroguedes;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ComparadorIgnorandoEspacosTest {
    private final Comparador comparador = new ComparadorIgnorandoEspacos();

    @Test
    void saidasIdenticasSaoIguais() {
        assertTrue(comparador.saoIguais("3\n", "3\n"));
    }

    @Test
    void saidasDiferentesNaoSaoIguais() {
        assertFalse(comparador.saoIguais("3\n", "4\n"));
    }

    @Test
    void saidasDiferentesComEspacoNoFimSaoIguais() {
        assertTrue(comparador.saoIguais("3\n", "3   \n"));
    }

    @Test 
    void linhasVaziasNoFimSaoIgnoradas() {
        assertTrue(comparador.saoIguais("3\n", "3\n\n\n"));
    }
    
    @Test
    void espacoNoInicioDaLinhaNaoEhIgnorado() {
        assertFalse(comparador.saoIguais("3\n", "   3\n"));
    }

    @Test 
    void linhaVaziaNoMeioNaoEhIgnorada() {
        assertFalse(comparador.saoIguais("3\n5\n", "3\n\n5\n"));
    }

    @Test
    void saidaVaziaQuandoEsperavaRespostaNaoEhIgual() {
        assertFalse(comparador.saoIguais("3\n", ""));
    }

    @Test
    void duasSaidasVaziasSaoIguais() {
        assertTrue(comparador.saoIguais("", ""));
    }

    @Test
    void espacosELinhasVaziasNoFimJuntosSaoIgnorados() {
        assertTrue(comparador.saoIguais("3\n5\n", "3   \n5\n\n\n"));
    }

    @Test
    void saidaSoComLinhasVaziasEquivaleASaidaVazia() {
        assertTrue(comparador.saoIguais("", "\n\n"));
    }
}
