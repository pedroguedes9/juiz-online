package br.dev.pedroguedes;

public enum Veredito {
    AC ("Accepted"),
    WA ("Wrong Answer"),
    CE ("Compilation Error"),
    TLE ("Time Limit Exceeded"),
    RE ("Runtime Error");

    private final String descricao;

    Veredito(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}