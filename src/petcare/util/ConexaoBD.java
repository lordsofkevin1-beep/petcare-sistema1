/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package petcare.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBD {
    private static final String URL = "jdbc:mysql://localhost:3306/petcare_db";
    private static final String USER = "root";
    private static final String PASSWORD = "19042005Ke"; 
    
    public static Connection getConexao() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException | SQLException e) {
            System.err.println("Erro na conexão: " + e.getMessage());
            return null;
        }
    }
    
    public static void main(String[] args) {
        // Teste de conexão
        Connection conn = getConexao();
        if (conn != null) {
            System.out.println("Conexão estabelecida com sucesso!");
            try { conn.close(); } catch (SQLException e) {}
        }
    }
}
