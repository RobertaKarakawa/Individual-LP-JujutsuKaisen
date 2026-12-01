package br.com.jujutsuacademy.model;

public class Jogador {
    private Integer id;
    private String nome;
    private Feiticeiro feiticeiro;
    private Integer vitorias = 0;
    private Integer derrotas = 0;
    public Jogador(Integer id, String nome, Feiticeiro feiticeiro) {
        this.id = id; this.nome = nome; this.feiticeiro = feiticeiro;
    }
    public Integer getId() { return id; }
    public String getNome() { return nome; }
    public Feiticeiro getFeiticeiro() { return feiticeiro; }
    public Integer getVitorias() { return vitorias; }
    public Integer getDerrotas() { return derrotas; }
    public void registrarVitoria() { vitorias++; }
    public void registrarDerrota() { derrotas++; }
    public String toString() { return feiticeiro.toString(); }
}
