/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Controlador;

import modelo.DetalleVenta;
import modelo.Venta;
import modelo.Mueble; 
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class DetalleVentaControlador {

    private Conexion conexion = new Conexion();

   public boolean guardar(DetalleVenta obj) {
    String sql = "INSERT INTO detalle_venta (id_venta, id_mueble, cantidad, subtotal, iva_monto) VALUES (?, ?, ?, ?, ?)";
    try (Connection con = conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, obj.getVenta().getIdVenta());
        ps.setInt(2, obj.getMueble().getIdMueble());
        ps.setInt(3, obj.getCantidad());
        ps.setDouble(4, obj.getSubtotal());
        ps.setDouble(5, obj.getIvaMonto());
        return ps.executeUpdate() > 0;
    } catch (SQLException e) {
        System.out.println("Error al guardar detalle: " + e.getMessage());
        return false;
    }
}

 public boolean actualizar(DetalleVenta obj) {
    String sql = "UPDATE detalle_venta SET id_venta = ?, id_mueble = ?, cantidad = ?, subtotal = ?, iva_monto = ? WHERE id_detalle = ?";
    try (Connection con = conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, obj.getVenta().getIdVenta());
        ps.setInt(2, obj.getMueble().getIdMueble());
        ps.setInt(3, obj.getCantidad());
        ps.setDouble(4, obj.getSubtotal());
        ps.setDouble(5, obj.getIvaMonto());
        ps.setInt(6, obj.getIdDetalle());
        return ps.executeUpdate() > 0;
    } catch (SQLException e) {
        System.out.println("Error al actualizar detalle: " + e.getMessage());
        return false;
    }
}

    public boolean eliminar(int id) {
        String sql = "DELETE FROM detalle_venta WHERE id_detalle = ?";
        try (Connection con = conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar detalle: " + e.getMessage());
            return false;
        }
    }

   public DetalleVenta buscarPorId(int id) {
    String sql = "SELECT * FROM detalle_venta WHERE id_detalle = ?";
    try (Connection con = conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, id);
        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                DetalleVenta d = new DetalleVenta();
                d.setIdDetalle(rs.getInt("id_detalle"));
                Venta venta = new VentaControlador().buscarPorId(rs.getInt("id_venta"));
                Mueble mueble = new MuebleControlador().buscarPorId(rs.getInt("id_mueble"));
                d.setVenta(venta);
                d.setMueble(mueble);
                d.setCantidad(rs.getInt("cantidad"));
                d.setSubtotal(rs.getDouble("subtotal"));
                d.setIvaMonto(rs.getDouble("iva_monto"));
                return d;
            }
        }
    } catch (SQLException e) {
        System.out.println("Error al buscar detalle: " + e.getMessage());
    }
    return null;
}

    public DefaultTableModel listarPorVenta(int idVenta) {
    DefaultTableModel modelo = new DefaultTableModel();
    modelo.addColumn("ID Detalle");
    modelo.addColumn("Mueble");
    modelo.addColumn("Cantidad");
    modelo.addColumn("Precio Unit.");
    modelo.addColumn("Subtotal");
    modelo.addColumn("IVA");
    modelo.addColumn("Total Línea");

    String sql = "SELECT d.id_detalle, m.nombre AS mueble, m.precio, d.cantidad, d.subtotal, d.iva_monto, (d.subtotal + d.iva_monto) AS total_linea " +
                 "FROM detalle_venta d " +
                 "JOIN mueble m ON d.id_mueble = m.id_mueble " +
                 "WHERE d.id_venta = ?";
    try (Connection con = conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, idVenta);
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Object[] fila = {
                    rs.getInt("id_detalle"),
                    rs.getString("mueble"),
                    rs.getInt("cantidad"),
                    rs.getDouble("precio"),
                    rs.getDouble("subtotal"),
                    rs.getDouble("iva_monto"),
                    rs.getDouble("total_linea")
                };
                modelo.addRow(fila);
            }
        }
    } catch (SQLException e) {
        System.out.println("Error al listar detalles por venta: " + e.getMessage());
    }
    return modelo;
}
    // Para listar todos (poco común, pero se puede)
    public DefaultTableModel listarTodos() {
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("ID Detalle");
        modelo.addColumn("Venta ID");
        modelo.addColumn("Mueble");
        modelo.addColumn("Cantidad");
        modelo.addColumn("Subtotal");

        String sql = "SELECT d.id_detalle, d.id_venta, m.nombre AS mueble, d.cantidad, d.subtotal " +
                     "FROM detalle_venta d " +
                     "JOIN mueble m ON d.id_mueble = m.id_mueble";
        try (Connection con = conexion.getConnection(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Object[] fila = {
                    rs.getInt("id_detalle"),
                    rs.getInt("id_venta"),
                    rs.getString("mueble"),
                    rs.getInt("cantidad"),
                    rs.getDouble("subtotal")
                };
                modelo.addRow(fila);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar detalles: " + e.getMessage());
        }
        return modelo;
    }
    
    
    
    
    
    
    
    // Método para eliminar todos los detalles de una venta
public boolean eliminarPorVenta(int idVenta) {
    String sql = "DELETE FROM detalle_venta WHERE id_venta = ?";
    try (Connection con = conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, idVenta);
        ps.executeUpdate();
        return true;
    } catch (SQLException e) {
        System.out.println("Error al eliminar detalles por venta: " + e.getMessage());
        return false;
    }
}

// Método para obtener lista de objetos DetalleVenta por idVenta
public List<DetalleVenta> listarDetallesPorVenta(int idVenta) {
    List<DetalleVenta> lista = new ArrayList<>();
    String sql = "SELECT * FROM detalle_venta WHERE id_venta = ?";
    try (Connection con = conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, idVenta);
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                DetalleVenta d = new DetalleVenta();
                d.setIdDetalle(rs.getInt("id_detalle"));
                // Obtener mueble
                Mueble m = new MuebleControlador().buscarPorId(rs.getInt("id_mueble"));
                d.setMueble(m);
                d.setCantidad(rs.getInt("cantidad"));
                d.setSubtotal(rs.getDouble("subtotal"));
                d.setIvaMonto(rs.getDouble("iva_monto"));
                // No cargamos la venta para evitar recursión
                lista.add(d);
            }
        }
    } catch (SQLException e) {
        System.out.println("Error al listar detalles por venta: " + e.getMessage());
    }
    return lista;
}
}