package br.dev.pedroguedes;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.io.IOException;
import java.nio.file.Path;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class JuizTest {
    private final Juiz juiz = new Juiz(new ComparadorIgnorandoEspacos(), new Compilador(), new Executor());
    private Problema problema;

    @BeforeEach 
    void carregarProblema() throws IOException {
        problema = Problema.carregar(Path.of("problemas/soma"));
    }

    @Test
    void solucaoCorretaRecebeAC() throws IOException, InterruptedException {
        Resultado resultado = juiz.julgar(Path.of("solucoes/soma_ac.cpp"), problema);
        assertEquals(Veredito.AC, resultado.veredito());
    }

    @Test
    void solucaoErradaRecebeWA() throws IOException, InterruptedException {
        Resultado resultado = juiz.julgar(Path.of("solucoes/soma_wa.cpp"), problema);
        assertEquals(Veredito.WA, resultado.veredito());
        assertEquals(1, resultado.numeroTeste());
    }

    @Test 
    void solucaoQueNaoCompilaRecebeCE() throws IOException, InterruptedException {
        Resultado resultado = juiz.julgar(Path.of("solucoes/soma_ce.cpp"), problema);
        assertEquals(Veredito.CE, resultado.veredito());
        assertFalse(resultado.mensagem().isBlank());
    }

    @Test 
    void solucaoComLoopInfinitoRecebeTLE() throws IOException, InterruptedException {
        Resultado resultado = juiz.julgar(Path.of("solucoes/soma_tle.cpp"), problema);
        assertEquals(Veredito.TLE, resultado.veredito());
        assertEquals(1, resultado.numeroTeste());
    }

    @Test
    void solucaoQueDividePorZeroRecebeRE() throws IOException, InterruptedException {
        Resultado resultado = juiz.julgar(Path.of("solucoes/soma_re.cpp"), problema);
        assertEquals(Veredito.RE, resultado.veredito());
        assertEquals(1, resultado.numeroTeste());
    }
    
    @Test
    void contagemCorretaRecebeAC() throws IOException, InterruptedException {
        Problema contagem = Problema.carregar(Path.of("problemas/contagem"));
        Resultado resultado = juiz.julgar(Path.of("solucoes/contagem_ac.cpp"), contagem);
        assertEquals(Veredito.AC, resultado.veredito());
    }
}

