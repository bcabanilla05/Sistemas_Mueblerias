/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Controlador;

 
import java.sql.*;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import modelo.Mueble;

public class MuebleControlador {

    private Conexion conexion = new Conexion();

   public boolean guardar(Mueble obj) {
    String sql = "INSERT INTO mueble (nombre, tipo, precio, stock, iva_porcentaje) VALUES (?, ?, ?, ?, ?)";
    try (Connection con = conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setString(1, obj.getNombre());
        ps.setString(2, obj.getTipo());
        ps.setDouble(3, obj.getPrecio());
        ps.setInt(4, obj.getStock());
        ps.setDouble(5, obj.getIvaPorcentaje());
        return ps.executeUpdate() > 0;
    } catch (SQLException e) {
        System.out.println("Error al guardar mueble: " + e.getMessage());
        return false;
    }
}

    public boolean actualizar(Mueble obj) {
    String sql = "UPDATE mueble SET nombre = ?, tipo = ?, precio = ?, stock = ?, iva_porcentaje = ? WHERE id_mueble = ?";
    try (Connection con = conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setString(1, obj.getNombre());
        ps.setString(2, obj.getTipo());
        ps.setDouble(3, obj.getPrecio());
        ps.setInt(4, obj.getStock());
        ps.setDouble(5, obj.getIvaPorcentaje());
        ps.setInt(6, obj.getIdMueble());
        return ps.executeUpdate() > 0;
    } catch (SQLException e) {
        System.out.println("Error al actualizar mueble: " + e.getMessage());
        return false;
    }
}

    public boolean eliminar(int id) {
        String sql = "DELETE FROM mueble WHERE id_mueble = ?";
        try (Connection con = conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar mueble: " + e.getMessage());
            return false;
        }
    }

 public Mueble buscarPorId(int id) {
    String sql = "SELECT * FROM mueble WHERE id_mueble = ?";
    try (Connection con = conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, id);
        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                Mueble m = new Mueble();
                m.setIdMueble(rs.getInt("id_mueble"));
                m.setNombre(rs.getString("nombre"));
                m.setTipo(rs.getString("tipo"));
                m.setPrecio(rs.getDouble("precio"));
                m.setStock(rs.getInt("stock"));
                m.setIvaPorcentaje(rs.getDouble("iva_porcentaje"));
                return m;
            }
        }
    } catch (SQLException e) {
        System.out.println("Error al buscar mueble: " + e.getMessage());
    }
    return null;
}

    public DefaultTableModel listar(JTable table) {
    DefaultTableModel modelo = new DefaultTableModel();
    modelo.addColumn("ID");
    modelo.addColumn("Nombre");
    modelo.addColumn("Tipo");
    modelo.addColumn("Precio");
    modelo.addColumn("Stock");
    modelo.addColumn("IVA %");

    String sql = "SELECT * FROM mueble ORDER BY nombre";
    try (Connection con = conexion.getConnection(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
        while (rs.next()) {
            Object[] fila = {
                rs.getInt("id_mueble"),
                rs.getString("nombre"),
                rs.getString("tipo"),
                rs.getDouble("precio"),
                rs.getInt("stock"),
                rs.getDouble("iva_porcentaje")
            };
            modelo.addRow(fila);
        }
    } catch (SQLException e) {
        System.out.println("Error al listar muebles: " + e.getMessage());
    }
    return modelo;
}

   public DefaultComboBoxModel<Mueble> listarParaComboBox() {
    DefaultComboBoxModel<Mueble> modelo = new DefaultComboBoxModel<>();
    String sql = "SELECT * FROM mueble ORDER BY nombre";
    try (Connection con = conexion.getConnection(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
        while (rs.next()) {
            Mueble m = new Mueble();
            m.setIdMueble(rs.getInt("id_mueble"));
            m.setNombre(rs.getString("nombre"));
            m.setTipo(rs.getString("tipo"));
            m.setPrecio(rs.getDouble("precio"));
            m.setStock(rs.getInt("stock"));
            m.setIvaPorcentaje(rs.getDouble("iva_porcentaje"));
            modelo.addElement(m);
        }
    } catch (SQLException e) {
        System.out.println("Error al cargar combo de muebles: " + e.getMessage());
    }
    return modelo;
}
}