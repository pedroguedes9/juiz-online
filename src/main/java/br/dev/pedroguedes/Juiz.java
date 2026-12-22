package br.dev.pedroguedes;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Juiz {
    private final Comparador comparador;
    private final Compilador compilador;
    private final Executor executor;
    public Juiz(Comparador comparador, Compilador compilador, Executor executor) {
        this.comparador = comparador;
        this.compilador = compilador;
        this.executor = executor;
    }

    public Resultado julgar(Path fonte, Problema problema) throws IOException, InterruptedException {
        Path pasta = Files.createTempDirectory("juiz-");
        try {
            ResultadoCompilacao resultadoCompilacao = compilador.compilar(fonte, pasta);
            if(!resultadoCompilacao.sucesso()) {
                return Resultado.erroDeCompilacao(resultadoCompilacao.mensagem());
            }
            for(CasoDeTeste casoDeTeste : problema.casosDeTeste()) {
                ResultadoExecucao resultadoExecucao = executor.executar(resultadoCompilacao.executavel(), casoDeTeste.entrada(), pasta, problema.limiteDeTempo());
                if(resultadoExecucao.excedeuTempo()) {
                    return Resultado.tempoLimiteExcedido(casoDeTeste.numero());
                } 
                if(resultadoExecucao.codigoSaida() != 0) {
                    return Resultado.erroDeExecucao(casoDeTeste.numero());
                }
                if(!comparador.saoIguais(casoDeTeste.saidaEsperada(), resultadoExecucao.saida())) {
                    return Resultado.respostaErrada(casoDeTeste.numero());
                }
            }
            return Resultado.aceito();
        } finally {
            apagarPasta(pasta);
        }
    }

    private void apagarPasta(Path pasta) throws IOException {
        try(var arquivos = Files.list(pasta)) {
            for(Path arquivo : arquivos.toList()) {
                Files.delete(arquivo);
            }
            Files.delete(pasta);
        }
    }
}
