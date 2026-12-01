package br.com.jujutsuacademy.ui;

import br.com.jujutsuacademy.dao.JujutsuDAO;
import br.com.jujutsuacademy.model.JogoDoAbate;
import br.com.jujutsuacademy.model.*;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class TelaAdversario extends JFrame {
    private final JujutsuDAO dao;
    private final JogoDoAbate jogo;
    private final Jogador jogador;
    private final JComboBox<Jogador> comboAdversarios = new JComboBox<>();

    public TelaAdversario(JujutsuDAO dao, JogoDoAbate jogo, Jogador jogador) {
        this.dao = dao;
        this.jogo = jogo;
        this.jogador = jogador;
        setTitle("Escolha seu adversário");
        setSize(540, 280);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel painel = new JPanel(new GridLayout(0, 1, 10, 12));
        painel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));
        painel.add(new JLabel("Seu feiticeiro: " + jogador.getFeiticeiro().getNome()
                + " | Poder: " + String.format("%.1f", jogador.getFeiticeiro().calcularPoder())));
        painel.add(new JLabel("Escolha um adversário (incluindo feiticeiros criados por outros jogadores):"));
        painel.add(comboAdversarios);

        JButton enfrentar = new JButton("Verificar confronto");
        enfrentar.addActionListener(e -> verificarConfronto());
        painel.add(enfrentar);
        setContentPane(painel);
        carregarAdversarios();
    }

    private void carregarAdversarios() {
        try {
            List<Jogador> adversarios = jogo.listarAdversarios(jogador);
            for (Jogador adversario : adversarios) comboAdversarios.addItem(adversario);
            if (adversarios.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ainda não existem outros feiticeiros disponíveis para combater.");
            }
        } catch (RuntimeException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Banco de dados", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void verificarConfronto() {
        Jogador adversario = (Jogador) comboAdversarios.getSelectedItem();
        if (adversario == null) {
            JOptionPane.showMessageDialog(this, "Não há adversários disponíveis.");
            return;
        }

        Boolean venceu = jogo.verificarVitoria(jogador, adversario);
        String resultado = venceu ? "VOCÊ SOBREVIVEU!" : "VOCÊ FOI DERROTADO!";
        String detalhes = "Seu poder: " + String.format("%.1f", jogador.getFeiticeiro().calcularPoder())
                + "\nPoder de " + adversario.getFeiticeiro().getNome() + ": "
                + String.format("%.1f", adversario.getFeiticeiro().calcularPoder())
                + "\n\n" + resultado + "\nVitórias: " + jogador.getVitorias() + " | Derrotas: " + jogador.getDerrotas();

        JOptionPane.showMessageDialog(this, detalhes, "Resultado do confronto",
                venceu ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.WARNING_MESSAGE);
    }
}
