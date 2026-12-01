package br.com.jujutsuacademy.dao;

import br.com.jujutsuacademy.exceptions.ErroBancoDadosException;
import br.com.jujutsuacademy.model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JujutsuDAO {
    public Jogador cadastrarJogador(Jogador jogador) {
        String sqlJogador = "INSERT INTO jogador (nome) VALUES (?)";
        String sqlFeiticeiro = "INSERT INTO feiticeiro (nome, idade, grau, energia_amaldicoada, id_tecnica, id_jogador, adversario) VALUES (?, ?, ?, ?, (SELECT id_tecnica FROM tecnica_amaldicoada WHERE nome = ?), ?, FALSE)";
        try (Connection con = Conexao.conectar()) {
            con.setAutoCommit(false);
            try (PreparedStatement pj = con.prepareStatement(sqlJogador, Statement.RETURN_GENERATED_KEYS);
                 PreparedStatement pf = con.prepareStatement(sqlFeiticeiro, Statement.RETURN_GENERATED_KEYS)) {
                pj.setString(1, jogador.getNome()); pj.executeUpdate();
                Integer idJogador;
                try (ResultSet rs = pj.getGeneratedKeys()) {
                    if (!rs.next()) throw new SQLException("ID do jogador não retornado.");
                    idJogador = rs.getInt(1);
                }
                Feiticeiro f = jogador.getFeiticeiro();
                pf.setString(1, f.getNome()); pf.setInt(2, f.getIdade()); pf.setString(3, f.getGrau());
                pf.setDouble(4, f.getEnergiaAmaldicoada()); pf.setString(5, f.getTecnica().getNome()); pf.setInt(6, idJogador);
                pf.executeUpdate();
                Integer idFeiticeiro;
                try (ResultSet rs = pf.getGeneratedKeys()) {
                    if (!rs.next()) throw new SQLException("ID do feiticeiro não retornado.");
                    idFeiticeiro = rs.getInt(1);
                }
                con.commit(); f.setId(idFeiticeiro);
                return new Jogador(idJogador, jogador.getNome(), f);
            } catch (SQLException e) { con.rollback(); throw e; }
        } catch (SQLException e) { throw new ErroBancoDadosException("Erro ao cadastrar jogador: " + e.getMessage()); }
    }

    public List<Jogador> listarJogadores() {
        List<Jogador> lista = new ArrayList<>();
        String sql = "SELECT f.*, t.nome AS nome_tecnica, j.nome AS nome_jogador FROM feiticeiro f JOIN tecnica_amaldicoada t ON f.id_tecnica = t.id_tecnica LEFT JOIN jogador j ON f.id_jogador = j.id_jogador ORDER BY f.nome";
        try (Connection con = Conexao.conectar(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                TecnicaAmaldicoada tecnica = buscarTecnica(rs.getString("nome_tecnica"));
                Feiticeiro feiticeiro = criarFeiticeiro(rs.getInt("id_feiticeiro"), rs.getString("nome"), rs.getInt("idade"), rs.getString("grau"), rs.getDouble("energia_amaldicoada"), tecnica);
                lista.add(new Jogador(rs.getObject("id_jogador", Integer.class), rs.getString("nome_jogador") == null ? feiticeiro.getNome() : rs.getString("nome_jogador"), feiticeiro));
            }
        } catch (SQLException e) { throw new ErroBancoDadosException("Erro ao carregar jogadores: " + e.getMessage()); }
        return lista;
    }
    private TecnicaAmaldicoada buscarTecnica(String nome) {
        for (TecnicaAmaldicoada tecnica : TecnicaAmaldicoada.values()) if (tecnica.getNome().equals(nome)) return tecnica;
        throw new ErroBancoDadosException("Técnica desconhecida: " + nome);
    }

    private Feiticeiro criarFeiticeiro(Integer id, String nome, Integer idade, String grau,
                                      Double energia, TecnicaAmaldicoada tecnica) {
        if ("Especial".equalsIgnoreCase(grau)) {
            return new FeiticeiroEspecial(id, nome, idade, energia, tecnica);
        }
        return new FeiticeiroComum(id, nome, idade, energia, tecnica);
    }
}
