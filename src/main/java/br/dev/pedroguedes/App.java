package br.dev.pedroguedes;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class App {
    public static void main(String[] args) {
        if(args.length != 2) {
            System.err.println("Você precisa enviar o arquivo do seu código e o problema que vai resolver");
            System.exit(1);
        }
        Path caminhoSubmissao = Path.of(args[0]);
        Path caminhoProblema = Path.of(args[1]);
        if (!Files.exists(caminhoSubmissao)) {
            System.err.printf("erro: arquivo não encontrado: %s%n", caminhoSubmissao);
            System.exit(1);
        }
        try {
            Juiz juiz = new Juiz(new ComparadorIgnorandoEspacos(), new Compilador(), new Executor());
            Problema problema = Problema.carregar(caminhoProblema);
            Resultado resultado = juiz.julgar(caminhoSubmissao, problema);
            Veredito veredito = resultado.veredito();
            System.out.printf("%s (%s)", veredito, veredito.getDescricao());
            switch (veredito) {
                case WA, TLE, RE -> System.out.printf(" no teste %d", resultado.numeroTeste());
                case CE -> System.out.printf("%n%s", resultado.mensagem());
                case AC -> {}
            }
            System.out.println();
        } catch (IOException e) {
            System.err.println("erro: " + e.getMessage());
            System.exit(1);
        } catch (InterruptedException e) {
            System.err.println("erro: " + e.getMessage());
            System.exit(1);
        }
    }
}
