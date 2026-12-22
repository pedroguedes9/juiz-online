package br.dev.pedroguedes;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Properties;

public record Problema(String enunciado, List<CasoDeTeste> casosDeTeste, Duration limiteDeTempo) {
    private static final String CHAVE_LIMITE_TEMPO = "limiteDeTempoMs";
    private static String carregaEnunciado(Path pasta) throws IOException {
        Path arquivoEnunciado = pasta.resolve("enunciado.md");
        return Files.readString(arquivoEnunciado);
    }

    private static Duration carregaLimiteDeTempo(Path pasta) throws IOException {
        Path arquivoPropriedades = pasta.resolve("problema.properties");
        Properties props = new Properties();
        try (var leitor = Files.newBufferedReader(arquivoPropriedades)) {
            props.load(leitor);
        } 
        String texto = props.getProperty(CHAVE_LIMITE_TEMPO);
        if(texto == null) {
            throw new IOException("problema.properties não tem a chave %s".formatted(CHAVE_LIMITE_TEMPO));
        }
        long limiteDeTempoMs;
        try {
            limiteDeTempoMs = Long.parseLong(texto.strip());
        } catch (NumberFormatException e) {
            throw new IOException("%s inválido: '%s'".formatted(CHAVE_LIMITE_TEMPO, texto), e);
        }
        if(limiteDeTempoMs <= 0) {
            throw new IOException("%s precisa ser maior que zero".formatted(CHAVE_LIMITE_TEMPO));
        }
        return Duration.ofMillis(limiteDeTempoMs);
    }


    public static Problema carregar(Path pasta) throws IOException {
        String enunciado = carregaEnunciado(pasta);
        Duration limiteDeTempo = carregaLimiteDeTempo(pasta);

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
        return new Problema(enunciado, List.copyOf(casos), limiteDeTempo);
    }
}
