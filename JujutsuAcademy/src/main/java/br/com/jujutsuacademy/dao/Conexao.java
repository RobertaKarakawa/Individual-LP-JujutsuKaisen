package br.com.jujutsuacademy.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    public static Connection conectar() throws SQLException {
        String url = System.getenv().getOrDefault(
                "DB_URL", "jdbc:mysql://localhost:3306/jujutsu_academy?useSSL=false&serverTimezone=UTC");
        String usuario = System.getenv().getOrDefault("DB_USER", "root");
        String senha = System.getenv().getOrDefault("DB_PASSWORD", "Cenoura123!");
        return DriverManager.getConnection(url, usuario, senha);
    }
}
