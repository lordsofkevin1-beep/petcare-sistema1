/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package petcare.database;

import java.sql.*;

public class ConexaoDB {
    public static Connection getConexao() {
        try {
            return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/petcare_db",  
                "root",
                "19042005Ke"
            );
        } catch (Exception e) {
            System.out.println("ERRO: " + e.getMessage());
            
            try {
                return DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/petcare",  
                    "root",
                    "19042005Ke"
                );
            } catch (Exception e2) {
                return null;
            }
        }
    }
}