package br.com.jujutsuacademy;

import br.com.jujutsuacademy.dao.JujutsuDAO;
import br.com.jujutsuacademy.ui.TelaInicial;

import javax.swing.*;
import br.com.jujutsuacademy.model.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JujutsuDAO dao = new JujutsuDAO();
            try {
                JogoDoAbate jogo = new JogoDoAbate();
                for (Jogador jogador : dao.listarJogadores()) jogo.cadastrarJogador(jogador);
                new TelaInicial(dao, jogo).setVisible(true);
            } catch (RuntimeException e) { JOptionPane.showMessageDialog(null, e.getMessage()); }
        });
    }
}
