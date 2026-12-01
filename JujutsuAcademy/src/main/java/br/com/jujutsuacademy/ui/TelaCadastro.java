package br.com.jujutsuacademy.ui;

import br.com.jujutsuacademy.dao.JujutsuDAO;
import br.com.jujutsuacademy.model.JogoDoAbate;
import br.com.jujutsuacademy.model.*;

import javax.swing.*;
import java.awt.*;

public class TelaCadastro extends JFrame {
    private final JujutsuDAO dao;
    private final JogoDoAbate jogo;
    private final TecnicaAmaldicoada tecnica;
    private final JTextField campoJogador = new JTextField(18);
    private final JTextField campoNome = new JTextField(18);
    private final JTextField campoIdade = new JTextField(5);
    private final JTextField campoEnergia = new JTextField(5);
    private final JComboBox<String> comboGrau;

    public TelaCadastro(JujutsuDAO dao, JogoDoAbate jogo, TecnicaAmaldicoada tecnica, Boolean podeSerEspecial) {
        this.dao = dao;
        this.jogo = jogo;
        this.tecnica = tecnica;
        if (podeSerEspecial) {
            comboGrau = new JComboBox<>(new String[]{"Comum", "Especial"});
        } else {
            comboGrau = new JComboBox<>(new String[]{"Comum"});
        }

        setTitle("Crie seu feiticeiro");
        setSize(570, 490);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel(new GridLayout(0, 2, 10, 12));
        painel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));
        painel.add(new JLabel("Nome do jogador:")); painel.add(campoJogador);
        painel.add(new JLabel("Nome do feiticeiro:")); painel.add(campoNome);
        painel.add(new JLabel("Idade (anos):")); painel.add(campoIdade);
        painel.add(new JLabel("Grau:")); painel.add(comboGrau);
        painel.add(new JLabel("Técnica sorteada:")); painel.add(new JLabel(tecnica.getNome()));
        painel.add(new JLabel("Energia amaldiçoada (0 a 100):")); painel.add(campoEnergia);

        JTextArea regras = new JTextArea("Limites de energia:\n"
                + "1 a 10 anos: até 25 (40 com Ilimitado)\n"
                + "11 a 15 anos: até 70 (85 com Ilimitado)\n"
                + "16 anos ou mais: até 85 (100 com Ilimitado)\n"
                + "Restrição Celestial: energia obrigatoriamente 0.");
        regras.setEditable(false);
        regras.setOpaque(false);
        regras.setFont(new Font("Arial", Font.PLAIN, 12));
        painel.add(new JLabel("Regras:")); painel.add(regras);

        JButton cadastrar = new JButton("Criar personagem");
        cadastrar.addActionListener(e -> cadastrar());
        painel.add(new JLabel("O poder não pode ultrapassar 100."));
        painel.add(cadastrar);
        setContentPane(painel);

        if (tecnica.getNome().equalsIgnoreCase("Restrição Celestial")) {
            campoEnergia.setText("0");
            campoEnergia.setEditable(false);
            campoEnergia.setToolTipText("Restrição Celestial não permite energia amaldiçoada.");
        }
    }

    private void cadastrar() {
        try {
            String nomeJogador = campoJogador.getText().trim();
            String nome = campoNome.getText().trim();
            if (nomeJogador.isEmpty()) {
                throw new IllegalArgumentException("Informe o nome do jogador.");
            }
            if (nome.isEmpty()) {
                throw new IllegalArgumentException("Informe o nome do feiticeiro.");
            }

            Integer idade = Integer.valueOf(campoIdade.getText().trim());
            Double energia = Double.valueOf(campoEnergia.getText().trim().replace(",", "."));
            String grau = (String) comboGrau.getSelectedItem();

            Feiticeiro feiticeiro;
            if ("Especial".equals(grau)) {
                feiticeiro = new FeiticeiroEspecial(0, nome, idade, energia, tecnica);
            } else {
                feiticeiro = new FeiticeiroComum(0, nome, idade, energia, tecnica);
            }

            Jogador participante = new Jogador(null, nomeJogador, feiticeiro);
            jogo.validarJogador(participante);
            participante = dao.cadastrarJogador(participante);
            jogo.cadastrarJogador(participante);
            JOptionPane.showMessageDialog(this,
                    "Feiticeiro criado!\nTécnica: " + tecnica.getNome()
                            + "\nGrau: " + feiticeiro.getGrau()
                            + "\nPoder calculado: " + String.format("%.1f", feiticeiro.calcularPoder()));
            new TelaAdversario(dao, jogo, participante).setVisible(true);
            dispose();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Idade e energia devem ser números. Preencha os dois campos corretamente.",
                    "Dados inválidos", JOptionPane.WARNING_MESSAGE);
        } catch (RuntimeException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(),
                    "Não foi possível criar o feiticeiro", JOptionPane.WARNING_MESSAGE);
        }
    }
}
