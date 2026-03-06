/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Controlador;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private Connection con;

    public Connection getConnection() {
        try {
            // Registrar driver (opcional desde JDBC 4.0, pero por si acaso)
            Class.forName("org.postgresql.Driver");
            
            String url = "jdbc:postgresql://localhost:2005/sistema_muebleria";
            String user = "postgres";
            String password = "Lucca0412";
            
            con = DriverManager.getConnection(url, user, password);
            return con;
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Error en conexión: " + e.toString());
        }
        return null;
    }
    
    // Método para cerrar conexión (opcional)
    public void closeConnection() {
        try {
            if (con != null && !con.isClosed()) {
                con.close();
            }
        } catch (SQLException e) {
            System.out.println("Error al cerrar conexión: " + e.toString());
        }
    }
}