/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Controlador;

 
import java.sql.*;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import modelo.Empleado;

public class EmpleadoControlador {

    private Conexion conexion = new Conexion();

    public boolean guardar(Empleado obj) {
        String sql = "INSERT INTO empleado (nombre, cargo, salario) VALUES (?, ?, ?)";
        try (Connection con = conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, obj.getNombre());
            ps.setString(2, obj.getCargo());
            ps.setDouble(3, obj.getSalario());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al guardar empleado: " + e.getMessage());
            return false;
        }
    }

    public boolean actualizar(Empleado obj) {
        String sql = "UPDATE empleado SET nombre = ?, cargo = ?, salario = ? WHERE id_empleado = ?";
        try (Connection con = conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, obj.getNombre());
            ps.setString(2, obj.getCargo());
            ps.setDouble(3, obj.getSalario());
            ps.setInt(4, obj.getIdEmpleado());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar empleado: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM empleado WHERE id_empleado = ?";
        try (Connection con = conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar empleado: " + e.getMessage());
            return false;
        }
    }

    public Empleado buscarPorId(int id) {
        String sql = "SELECT * FROM empleado WHERE id_empleado = ?";
        try (Connection con = conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Empleado e = new Empleado();
                    e.setIdEmpleado(rs.getInt("id_empleado"));
                    e.setNombre(rs.getString("nombre"));
                    e.setCargo(rs.getString("cargo"));
                    e.setSalario(rs.getDouble("salario"));
                    return e;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar empleado: " + e.getMessage());
        }
        return null;
    }

    public DefaultTableModel listar(JTable table) {
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Nombre");
        modelo.addColumn("Cargo");
        modelo.addColumn("Salario");

        String sql = "SELECT * FROM empleado ORDER BY nombre";
        try (Connection con = conexion.getConnection(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Object[] fila = {
                    rs.getInt("id_empleado"),
                    rs.getString("nombre"),
                    rs.getString("cargo"),
                    rs.getDouble("salario")
                };
                modelo.addRow(fila);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar empleados: " + e.getMessage());
        }
        return modelo;
    }

    public DefaultComboBoxModel<Empleado> listarParaComboBox() {
        DefaultComboBoxModel<Empleado> modelo = new DefaultComboBoxModel<>();
        String sql = "SELECT * FROM empleado ORDER BY nombre";
        try (Connection con = conexion.getConnection(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Empleado e = new Empleado();
                e.setIdEmpleado(rs.getInt("id_empleado"));
                e.setNombre(rs.getString("nombre"));
                e.setCargo(rs.getString("cargo"));
                e.setSalario(rs.getDouble("salario"));
                modelo.addElement(e);
            }
        } catch (SQLException e) {
            System.out.println("Error al cargar combo de empleados: " + e.getMessage());
        }
        return modelo;
    }
}