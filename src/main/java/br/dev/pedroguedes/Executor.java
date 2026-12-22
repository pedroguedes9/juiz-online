package br.dev.pedroguedes;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class Executor {
    public ResultadoExecucao executar(Path executavel, String entrada, Path pasta, Duration limiteDeTempo) throws IOException, InterruptedException {
        Path caminhoEntrada = pasta.resolve("entrada.txt");
        Path caminhoSaida = pasta.resolve("saida.txt");
        Files.writeString(caminhoEntrada, entrada);
        ProcessBuilder pb = new ProcessBuilder(executavel.toString());
        pb.redirectInput(caminhoEntrada.toFile());
        pb.redirectOutput(caminhoSaida.toFile());
        pb.redirectError(ProcessBuilder.Redirect.DISCARD);
        Process processo = pb.start();
        boolean terminou = processo.waitFor(limiteDeTempo.toMillis(), TimeUnit.MILLISECONDS);
        String saida;
        int codigo;
        if(terminou) {
            saida = Files.readString(caminhoSaida);
            codigo = processo.waitFor();
            return new ResultadoExecucao(saida, codigo, false);
        } else {
            processo.destroyForcibly();
            codigo = processo.waitFor();
            return new ResultadoExecucao("", codigo, true);
        }
    }
}
