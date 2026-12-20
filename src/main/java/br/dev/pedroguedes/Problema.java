package br.dev.pedroguedes;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public record Problema(String enunciado, List<CasoDeTeste> casosDeTeste) {
    private static String carregaEnunciado(Path pasta) throws IOException {
        Path arquivoEnunciado = pasta.resolve("enunciado.md");
        return Files.readString(arquivoEnunciado);
    }
    public static Problema carregar(Path pasta) throws IOException {
        String enunciado = carregaEnunciado(pasta);

        List<CasoDeTeste> casos = new ArrayList<>();
        Path pastaTestes = pasta.resolve("testes");

        try (var arquivos = Files.list(pastaTestes)) {
            for (Path arquivo : arquivos.toList()) {
                if(!arquivo.getFileName().toString().endsWith(".in")){
                    continue;
                }
                int num = Integer.parseInt((arquivo.getFileName().toString().replace(".in", "")));
                Path pathOut = pastaTestes.resolve(num + ".out");
                String in = Files.readString(arquivo);
                String out = Files.readString(pathOut);
                casos.add(new CasoDeTeste(in, out, num));
            }
        }
        casos.sort(Comparator.comparingInt(CasoDeTeste::numero));
        return new Problema(enunciado, List.copyOf(casos));
    }
}
