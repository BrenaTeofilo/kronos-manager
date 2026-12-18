package br.com.kronos.factory;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {
    private static final String URL = "jdbc:mysql://localhost:3306/kronos_manager?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection connect() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("[SUCESSO]: Conectado ao MySQL com sucesso!");
            return conn;
        } catch (ClassNotFoundException e) {
            System.out.println("[ERRO]: Driver do MySQL não encontrado nas Libraries: " + e.getMessage());
            return null;
        } catch (SQLException e) {
            System.out.println("[ERRO]: Falha ao conectar ao banco de dados: " + e.getMessage());
            return null;
        }
    }
}
