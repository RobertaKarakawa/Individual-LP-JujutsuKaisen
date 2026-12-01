package br.com.jujutsuacademy.ui;

import br.com.jujutsuacademy.dao.JujutsuDAO;
import br.com.jujutsuacademy.model.JogoDoAbate;
import br.com.jujutsuacademy.model.TecnicaAmaldicoada;

import javax.swing.*;
import java.awt.*;

public class TelaSorteioTecnica extends JFrame {
    private final JujutsuDAO dao;
    private final JogoDoAbate jogo;
    private final TecnicaAmaldicoada tecnica;

    public TelaSorteioTecnica(JujutsuDAO dao, JogoDoAbate jogo) {
        this.dao = dao;
        this.jogo = jogo;
        this.tecnica = jogo.sortearTecnica();

        setTitle("Sorteio da tecnica amaldicoada");
        setSize(560, 360);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel(new BorderLayout(15, 15));
        painel.setBorder(BorderFactory.createEmptyBorder(30, 35, 30, 35));

        JLabel titulo = new JLabel("SUA TECNICA FOI SORTEADA!", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 22));

        JTextArea descricao = new JTextArea("A tecnica que o destino escolheu para voce foi:\n\n"
                + tecnica.getNome() + "\n\n" + tecnica.getDescricao()
                + "\n\nPoder da tecnica: " + tecnica.getPoder());
        descricao.setFont(new Font("Arial", Font.PLAIN, 16));
        descricao.setEditable(false);
        descricao.setLineWrap(true);
        descricao.setWrapStyleWord(true);
        descricao.setOpaque(false);

        JButton continuar = new JButton("CONTINUAR");
        continuar.addActionListener(e -> {
            new TelaPerguntaGrau(dao, jogo, tecnica).setVisible(true);
            dispose();
        });

        painel.add(titulo, BorderLayout.NORTH);
        painel.add(descricao, BorderLayout.CENTER);
        JPanel rodape = new JPanel();
        rodape.add(continuar);
        painel.add(rodape, BorderLayout.SOUTH);
        setContentPane(painel);
    }
}
