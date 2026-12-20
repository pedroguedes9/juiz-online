package br.dev.pedroguedes;

import java.io.IOException;
import java.nio.file.Path;

public class Compilador {
    public ResultadoCompilacao compilar(Path fonte, Path pasta) throws IOException, InterruptedException {
        Path executavel = pasta.resolve("solucao");
        ProcessBuilder pb = new ProcessBuilder("g++", fonte.toString(), "-o", executavel.toString());
        pb.redirectErrorStream(true);
        Process processo = pb.start();
        String saida = new String(processo.getInputStream().readAllBytes());
        int codigo = processo.waitFor();
        return new ResultadoCompilacao(codigo == 0, saida, executavel);
    }
}
