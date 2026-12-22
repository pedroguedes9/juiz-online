package br.dev.pedroguedes;

import java.util.Objects;

// numeroTeste = 0 quando não se aplica (AC e CE)
// mensagem = "" quando não se aplica (AC, WA, TLE e RE)

public record Resultado(Veredito veredito, int numeroTeste, String mensagem) {
    public Resultado {
        Objects.requireNonNull(veredito, "veredito não pode ser null");
        Objects.requireNonNull(mensagem, "mensagem não pode ser null");
        switch (veredito) {
            case AC -> {
                if (numeroTeste != 0 || !mensagem.isEmpty()) {
                    throw new IllegalArgumentException("AC não tem número de teste nem mensagem");
                }
            }
            case WA -> {
                if (numeroTeste <= 0 || !mensagem.isEmpty()) {
                    throw new IllegalArgumentException("WA precisa de um número de teste válido e não tem mensagem");
                }
            }
            case CE -> {
                if (numeroTeste != 0 || mensagem.isBlank()) {
                    throw new IllegalArgumentException("CE não tem número de teste e precisa da mensagem do compilador");
                }
            }
            case TLE -> {
                if (numeroTeste <= 0 || !mensagem.isEmpty()) {
                    throw new IllegalArgumentException("TLE precisa de um número de teste válido e não tem mensagem");
                }
            }
            case RE -> {
                if (numeroTeste <= 0 || !mensagem.isEmpty()) {
                    throw new IllegalArgumentException("RE precisa de um número de teste válido e não tem mensagem");
                }   
            }
        }
    }

    public static Resultado aceito() {
        return new Resultado(Veredito.AC, 0, "");
    }

    public static Resultado respostaErrada(int numeroTeste) {
        return new Resultado(Veredito.WA, numeroTeste, "");
    }

    public static Resultado erroDeCompilacao(String mensagem) {
        return new Resultado(Veredito.CE, 0, mensagem);
    }

    public static Resultado tempoLimiteExcedido(int numeroTeste) {
        return new Resultado(Veredito.TLE, numeroTeste, "");
    }

    public static Resultado erroDeExecucao(int numeroTeste) {
        return new Resultado(Veredito.RE, numeroTeste, "");
    }
}
