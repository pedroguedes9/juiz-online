package br.dev.pedroguedes;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Executor {
    public ResultadoExecucao executar(Path executavel, String entrada, Path pasta) throws IOException, InterruptedException {
        Path caminho = pasta.resolve("entrada.txt");
        Files.writeString(caminho, entrada);
        ProcessBuilder pb = new ProcessBuilder(executavel.toString());
        pb.redirectInput(caminho.toFile());
        pb.redirectError(ProcessBuilder.Redirect.DISCARD);
        Process processo = pb.start();
        String saida = new String(processo.getInputStream().readAllBytes());
        int codigo = processo.waitFor();
        return new ResultadoExecucao(saida, codigo);
    }
}
