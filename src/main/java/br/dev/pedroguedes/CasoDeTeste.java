package br.dev.pedroguedes;

public record CasoDeTeste(String entrada, String saidaEsperada, int numero) { 
    public CasoDeTeste {
        if(numero <= 0)
        {
            throw new IllegalArgumentException("Número inválido: " + numero);
        }
    }
} 