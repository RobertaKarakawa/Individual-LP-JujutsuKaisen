package br.com.jujutsuacademy.ui;

import br.com.jujutsuacademy.dao.JujutsuDAO;
import br.com.jujutsuacademy.model.JogoDoAbate;
import br.com.jujutsuacademy.model.TecnicaAmaldicoada;

import javax.swing.*;
import java.awt.*;

public class TelaPerguntaGrau extends JFrame {
    private final JujutsuDAO dao;
    private final JogoDoAbate jogo;
    private final TecnicaAmaldicoada tecnica;

    public TelaPerguntaGrau(JujutsuDAO dao, JogoDoAbate jogo, TecnicaAmaldicoada tecnica) {
        this.dao = dao;
        this.jogo = jogo;
        this.tecnica = tecnica;

        setTitle("Conhecimento sobre Jujutsu");
        setSize(520, 270);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel(new BorderLayout(15, 15));
        painel.setBorder(BorderFactory.createEmptyBorder(30, 35, 30, 35));
        JLabel pergunta = new JLabel("Satoru é o feiticeiro mais forte?", SwingConstants.CENTER);
        pergunta.setFont(new Font("Arial", Font.BOLD, 20));

        JLabel explicacao = new JLabel("A sua resposta definirá o grau disponível para seu feiticeiro.", SwingConstants.CENTER);
        JButton sim = new JButton("SIM");
        JButton nao = new JButton("NÃO");

        sim.addActionListener(e -> abrirCadastro(true));
        nao.addActionListener(e -> abrirCadastro(false));

        JPanel botoes = new JPanel();
        botoes.add(sim);
        botoes.add(nao);
        painel.add(pergunta, BorderLayout.NORTH);
        painel.add(explicacao, BorderLayout.CENTER);
        painel.add(botoes, BorderLayout.SOUTH);
        setContentPane(painel);
    }

    private void abrirCadastro(Boolean podeSerEspecial) {
        new TelaCadastro(dao, jogo, tecnica, podeSerEspecial).setVisible(true);
        dispose();
    }
}
