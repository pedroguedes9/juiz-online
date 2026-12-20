package br.dev.pedroguedes;

import java.nio.file.Path;

public record ResultadoCompilacao(boolean sucesso, String mensagem, Path executavel) {
    
}
