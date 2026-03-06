/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Controlador;

import modelo.Venta;
import modelo.Cliente;
import modelo.Empleado;
import modelo.Mueble; 
import java.sql.*;
import java.time.LocalDate;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class VentaControlador {

    private Conexion conexion = new Conexion();

  public boolean guardar(Venta obj) {
    String sql = "INSERT INTO venta (id_cliente, id_empleado, fecha, subtotal, iva_total, total) VALUES (?, ?, ?, ?, ?, ?)";
    try (Connection con = conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
        ps.setInt(1, obj.getCliente().getIdCliente());
        ps.setInt(2, obj.getEmpleado().getIdEmpleado());
        ps.setDate(3, Date.valueOf(obj.getFecha()));
        ps.setDouble(4, obj.getSubtotal());
        ps.setDouble(5, obj.getIvaTotal());
        ps.setDouble(6, obj.getTotal());
        int affected = ps.executeUpdate();
        if (affected > 0) {
            // Obtener el id generado para la venta
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    obj.setIdVenta(rs.getInt(1));
                }
            }
            return true;
        }
        return false;
    } catch (SQLException e) {
        System.out.println("Error al guardar venta: " + e.getMessage());
        return false;
    }
}

  public boolean actualizar(Venta obj) {
    String sql = "UPDATE venta SET id_cliente = ?, id_empleado = ?, fecha = ?, subtotal = ?, iva_total = ?, total = ? WHERE id_venta = ?";
    try (Connection con = conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, obj.getCliente().getIdCliente());
        ps.setInt(2, obj.getEmpleado().getIdEmpleado());
        ps.setDate(3, Date.valueOf(obj.getFecha()));
        ps.setDouble(4, obj.getSubtotal());
        ps.setDouble(5, obj.getIvaTotal());
        ps.setDouble(6, obj.getTotal());
        ps.setInt(7, obj.getIdVenta());
        return ps.executeUpdate() > 0;
    } catch (SQLException e) {
        System.out.println("Error al actualizar venta: " + e.getMessage());
        return false;
    }
}
    public boolean eliminar(int id) {
        String sql = "DELETE FROM venta WHERE id_venta = ?";
        try (Connection con = conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar venta: " + e.getMessage());
            return false;
        }
    }

  public Venta buscarPorId(int id) {
    String sql = "SELECT * FROM venta WHERE id_venta = ?";
    try (Connection con = conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, id);
        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                Venta v = new Venta();
                v.setIdVenta(rs.getInt("id_venta"));
                Cliente cliente = new ClienteControlador().buscarPorId(rs.getInt("id_cliente"));
                Empleado empleado = new EmpleadoControlador().buscarPorId(rs.getInt("id_empleado"));
                v.setCliente(cliente);
                v.setEmpleado(empleado);
                v.setFecha(rs.getDate("fecha").toLocalDate());
                v.setSubtotal(rs.getDouble("subtotal"));
                v.setIvaTotal(rs.getDouble("iva_total"));
                v.setTotal(rs.getDouble("total"));
                return v;
            }
        }
    } catch (SQLException e) {
        System.out.println("Error al buscar venta: " + e.getMessage());
    }
    return null;
}
  public DefaultTableModel listar(JTable table) {
    DefaultTableModel modelo = new DefaultTableModel();
    modelo.addColumn("ID Venta");
    modelo.addColumn("Cliente");
    modelo.addColumn("Empleado");
    modelo.addColumn("Fecha");
    modelo.addColumn("Subtotal");
    modelo.addColumn("IVA");
    modelo.addColumn("Total");

    String sql = "SELECT v.id_venta, c.nombre AS cliente, e.nombre AS empleado, v.fecha, v.subtotal, v.iva_total, v.total " +
                 "FROM venta v " +
                 "JOIN cliente c ON v.id_cliente = c.id_cliente " +
                 "JOIN empleado e ON v.id_empleado = e.id_empleado " +
                 "ORDER BY v.fecha DESC";
    try (Connection con = conexion.getConnection(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
        while (rs.next()) {
            Object[] fila = {
                rs.getInt("id_venta"),
                rs.getString("cliente"),
                rs.getString("empleado"),
                rs.getDate("fecha"),
                rs.getDouble("subtotal"),
                rs.getDouble("iva_total"),
                rs.getDouble("total")
            };
            modelo.addRow(fila);
        }
    } catch (SQLException e) {
        System.out.println("Error al listar ventas: " + e.getMessage());
    }
    return modelo;
}

    // ComboBox de ventas (no suele ser necesario, pero se provee)
    public DefaultComboBoxModel<Venta> listarParaComboBox() {
        DefaultComboBoxModel<Venta> modelo = new DefaultComboBoxModel<>();
        String sql = "SELECT * FROM venta ORDER BY fecha DESC";
        try (Connection con = conexion.getConnection(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Venta v = new Venta();
                v.setIdVenta(rs.getInt("id_venta"));
                // Solo cargamos los IDs, no los objetos completos para no saturar
                v.setFecha(rs.getDate("fecha").toLocalDate());
                v.setTotal(rs.getDouble("total"));
                modelo.addElement(v);
            }
        } catch (SQLException e) {
            System.out.println("Error al cargar combo de ventas: " + e.getMessage());
        }
        return modelo;
    }
    
    
    
    
    // Método para obtener el último ID insertado (no seguro en entornos concurrentes, pero para ejemplo sirve)
// Alternativa: modificar guardar para que devuelva el ID con RETURNING.
public int obtenerUltimoId() {
    String sql = "SELECT MAX(id_venta) FROM venta";
    try (Connection con = conexion.getConnection(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
        if (rs.next()) {
            return rs.getInt(1);
        }
    } catch (SQLException e) {
        System.out.println("Error al obtener último id: " + e.getMessage());
    }
    return -1;
}
}