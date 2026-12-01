package br.com.jujutsuacademy.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import br.com.jujutsuacademy.exceptions.DadosInvalidosException;

public class JogoDoAbate {
    private final List<Jogador> jogadores;

    public JogoDoAbate() { jogadores = new ArrayList<>(); }
    public List<Jogador> getJogadores() { return new ArrayList<>(jogadores); }

    public void validarJogador(Jogador jogador) {
        if (jogador == null || jogador.getFeiticeiro() == null || jogador.getNome() == null || jogador.getNome().isBlank())
            throw new DadosInvalidosException("Informe jogador, nome e feiticeiro.");
        jogador.getFeiticeiro().validarEnergia();
        for (Jogador existente : jogadores) {
            if (existente == jogador || (jogador.getFeiticeiro().getId() != null && jogador.getFeiticeiro().getId() > 0 && jogador.getFeiticeiro().getId().equals(existente.getFeiticeiro().getId())))
                throw new DadosInvalidosException("Feiticeiro já cadastrado.");
        }
    }
    public void cadastrarJogador(Jogador jogador) {
        validarJogador(jogador);
        jogadores.add(jogador);
    }
    public List<Jogador> listarAdversarios(Jogador jogador) {
        if (!jogadores.contains(jogador)) throw new DadosInvalidosException("Jogador não cadastrado.");
        List<Jogador> lista = new ArrayList<>();
        for (Jogador adversario : jogadores) if (adversario != jogador) lista.add(adversario);
        return lista;
    }
    public TecnicaAmaldicoada sortearTecnica() {
        TecnicaAmaldicoada[] tecnicas = TecnicaAmaldicoada.values();
        Integer indice = new Random().nextInt(tecnicas.length);
        return tecnicas[indice];
    }
    public Boolean verificarVitoria(Jogador jogador, Jogador adversario) {
        if (jogador == null || adversario == null || jogador == adversario || !jogadores.contains(jogador) || !jogadores.contains(adversario))
            throw new DadosInvalidosException("Selecione dois jogadores cadastrados e diferentes.");
        Boolean venceu = jogador.getFeiticeiro().calcularPoder() >= adversario.getFeiticeiro().calcularPoder();
        if (venceu) { jogador.registrarVitoria(); adversario.registrarDerrota(); }
        else { jogador.registrarDerrota(); adversario.registrarVitoria(); }
        return venceu;
    }
}
