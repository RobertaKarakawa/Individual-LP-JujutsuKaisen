package br.com.jujutsuacademy.ui;

import br.com.jujutsuacademy.dao.JujutsuDAO;
import br.com.jujutsuacademy.model.JogoDoAbate;
import javax.swing.*;
import java.awt.*;

public class TelaInicial extends JFrame {
    private final JujutsuDAO dao;
    private final JogoDoAbate jogo;

    public TelaInicial(JujutsuDAO dao, JogoDoAbate jogo) {
        this.dao = dao;
        this.jogo = jogo;
        setTitle("Jujutsu Academy | Jogo do Abate");
        setSize(760, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel(new BorderLayout(18, 18));
        painel.setBorder(BorderFactory.createEmptyBorder(35, 45, 35, 45));
        painel.setBackground(new Color(24, 24, 32));

        JLabel titulo = new JLabel("JUJUTSU ACADEMY", SwingConstants.CENTER);
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 30));

        JTextArea historia = new JTextArea(
                "O Jogo do Abate começou.\n\n" +
                "Após a ativação do ritual de Kenjaku, pessoas que antes não eram feiticeiras " +
                "despertaram técnicas amaldiçoadas e foram forçadas a participar deste jogo mortal.\n\n" +
                "Receba uma técnica amaldiçoada sorteada, crie seu feiticeiro e descubra se você sobreviveria " +
                "ao enfrentar os participantes do Jogo do Abate.");
        historia.setWrapStyleWord(true);
        historia.setLineWrap(true);
        historia.setEditable(false);
        historia.setOpaque(false);
        historia.setForeground(new Color(230, 230, 235));
        historia.setFont(new Font("Arial", Font.PLAIN, 17));

        JButton iniciar = new JButton("INICIAR JOGO");
        iniciar.setFont(new Font("Arial", Font.BOLD, 16));
        iniciar.addActionListener(e -> { new TelaSorteioTecnica(dao, jogo).setVisible(true); dispose(); });

        painel.add(titulo, BorderLayout.NORTH);
        painel.add(historia, BorderLayout.CENTER);
        JPanel rodape = new JPanel();
        rodape.setOpaque(false);
        rodape.add(iniciar);
        painel.add(rodape, BorderLayout.SOUTH);
        setContentPane(painel);
    }
}
