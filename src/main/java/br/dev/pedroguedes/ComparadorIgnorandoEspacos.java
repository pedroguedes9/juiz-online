package br.dev.pedroguedes;

import java.util.ArrayList;
import java.util.List;

public class ComparadorIgnorandoEspacos implements Comparador{
    @Override
    public boolean saoIguais(String saidaEsperada, String saidaObtida) {
        List<String> esperadaNormalizada = normalizar(saidaEsperada);
        List<String> obtidaNormalizada = normalizar(saidaObtida);
        return esperadaNormalizada.equals(obtidaNormalizada);
    }
    private List<String> normalizar(String texto) {
        List<String> linhas = texto.lines().toList();
        List<String> linhasEditaveis = new ArrayList<>(linhas);
        for(int i = 0; i < linhasEditaveis.size(); i++)
        {
            String atual = linhasEditaveis.get(i);
            linhasEditaveis.set(i, atual.stripTrailing());
        }

        while (!linhasEditaveis.isEmpty() && linhasEditaveis.get(linhasEditaveis.size() - 1).isBlank()) {
            linhasEditaveis.remove(linhasEditaveis.size() - 1);
        }

        return linhasEditaveis;
    }
}
