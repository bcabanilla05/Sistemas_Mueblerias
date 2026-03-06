/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Controlador;

 
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import modelo.Cliente;

public class ClienteControlador {

    private Conexion conexion = new Conexion();

    // Método para agregar un nuevo cliente
    public boolean agregar(Cliente cliente) {
        String sql = "INSERT INTO cliente (nombre, cedula, telefono, direccion) VALUES (?, ?, ?, ?)";
        try (Connection con = conexion.getConnection();
             PreparedStatement pst = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pst.setString(1, cliente.getNombre());
            pst.setString(2, cliente.getCedula());
            pst.setString(3, cliente.getTelefono());
            pst.setString(4, cliente.getDireccion());
            int affected = pst.executeUpdate();
            if (affected > 0) {
                // Obtener el id generado
                ResultSet rs = pst.getGeneratedKeys();
                if (rs.next()) {
                    cliente.setIdCliente(rs.getInt(1));
                }
                JOptionPane.showMessageDialog(null, "Cliente agregado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                return true;
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al agregar cliente: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        return false;
    }

    // Método para actualizar un cliente existente
    public boolean actualizar(Cliente cliente) {
        String sql = "UPDATE cliente SET nombre = ?, cedula = ?, telefono = ?, direccion = ? WHERE id_cliente = ?";
        try (Connection con = conexion.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, cliente.getNombre());
            pst.setString(2, cliente.getCedula());
            pst.setString(3, cliente.getTelefono());
            pst.setString(4, cliente.getDireccion());
            pst.setInt(5, cliente.getIdCliente());
            int affected = pst.executeUpdate();
            if (affected > 0) {
                JOptionPane.showMessageDialog(null, "Cliente actualizado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                return true;
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró el cliente con ID: " + cliente.getIdCliente(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar cliente: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        return false;
    }

    // Método para eliminar un cliente por ID
    public boolean eliminar(int id) {
        String sql = "DELETE FROM cliente WHERE id_cliente = ?";
        try (Connection con = conexion.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, id);
            int affected = pst.executeUpdate();
            if (affected > 0) {
                JOptionPane.showMessageDialog(null, "Cliente eliminado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                return true;
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró el cliente con ID: " + id, "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar cliente: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        return false;
    }

    // Método para buscar un cliente por ID (retorna el objeto Cliente o null si no existe)
    public Cliente buscarPorId(int id) {
        String sql = "SELECT id_cliente, nombre, cedula, telefono, direccion FROM cliente WHERE id_cliente = ?";
        try (Connection con = conexion.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, id);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    Cliente cliente = new Cliente();
                    cliente.setIdCliente(rs.getInt("id_cliente"));
                    cliente.setNombre(rs.getString("nombre"));
                    cliente.setCedula(rs.getString("cedula"));
                    cliente.setTelefono(rs.getString("telefono"));
                    cliente.setDireccion(rs.getString("direccion"));
                    return cliente;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar cliente: " + e.getMessage());
        }
        return null;
    }

    // Método para listar todos los clientes en un DefaultTableModel (para JTable)
    public DefaultTableModel listar(JTable table) {
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("CÉDULA");
        modelo.addColumn("NOMBRE");
        modelo.addColumn("TELÉFONO");
        modelo.addColumn("DIRECCIÓN");

        String sql = "SELECT id_cliente, cedula, nombre, telefono, direccion FROM cliente ORDER BY nombre";
        try (Connection con = conexion.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Object[] fila = new Object[5];
                fila[0] = rs.getInt("id_cliente");
                fila[1] = rs.getString("cedula");
                fila[2] = rs.getString("nombre");
                fila[3] = rs.getString("telefono");
                fila[4] = rs.getString("direccion");
                modelo.addRow(fila);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar clientes: " + e.getMessage());
        }
        return modelo;
    }

    // Método para listar clientes filtrados por ID (retorna DefaultTableModel con una sola fila si existe)
    public DefaultTableModel listarPorId(JTable table, int id) {
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("CÉDULA");
        modelo.addColumn("NOMBRE");
        modelo.addColumn("TELÉFONO");
        modelo.addColumn("DIRECCIÓN");

        String sql = "SELECT id_cliente, cedula, nombre, telefono, direccion FROM cliente WHERE id_cliente = ?";
        try (Connection con = conexion.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, id);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    Object[] fila = new Object[5];
                    fila[0] = rs.getInt("id_cliente");
                    fila[1] = rs.getString("cedula");
                    fila[2] = rs.getString("nombre");
                    fila[3] = rs.getString("telefono");
                    fila[4] = rs.getString("direccion");
                    modelo.addRow(fila);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar cliente por ID: " + e.getMessage());
        }
        return modelo;
    }

    // Método para obtener un DefaultComboBoxModel<Cliente> con todos los clientes
    public DefaultComboBoxModel<Cliente> listarParaComboBox() {
        DefaultComboBoxModel<Cliente> modelo = new DefaultComboBoxModel<>();
        String sql = "SELECT id_cliente, nombre, cedula, telefono, direccion FROM cliente ORDER BY nombre";
        try (Connection con = conexion.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Cliente cliente = new Cliente();
                cliente.setIdCliente(rs.getInt("id_cliente"));
                cliente.setNombre(rs.getString("nombre"));
                cliente.setCedula(rs.getString("cedula"));
                cliente.setTelefono(rs.getString("telefono"));
                cliente.setDireccion(rs.getString("direccion"));
                modelo.addElement(cliente);
            }
        } catch (SQLException e) {
            System.out.println("Error al cargar combo: " + e.getMessage());
        }
        return modelo;
    }

    // Método adicional: obtener lista de clientes como List<Cliente> (útil para otros fines)
    public List<Cliente> listarTodos() {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT id_cliente, nombre, cedula, telefono, direccion FROM cliente ORDER BY nombre";
        try (Connection con = conexion.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Cliente cliente = new Cliente();
                cliente.setIdCliente(rs.getInt("id_cliente"));
                cliente.setNombre(rs.getString("nombre"));
                cliente.setCedula(rs.getString("cedula"));
                cliente.setTelefono(rs.getString("telefono"));
                cliente.setDireccion(rs.getString("direccion"));
                lista.add(cliente);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar clientes: " + e.getMessage());
        }
        return lista;
    }
}