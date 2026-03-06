/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JInternalFrame.java to edit this template
 */
package vista;
import Controlador.MuebleControlador;
import modelo.Mueble;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
/**
 *
 * @author Pixel PC
 */
public class MuebleJIF extends javax.swing.JInternalFrame {

    private MuebleControlador controlador;
    private int idMuebleSeleccionado = -1;
    /**
     * Creates new form MuebleJIF
     */
    public MuebleJIF() {
        FondoPanel fondo = new FondoPanel("/imagenes/dos.jpg");
        this.setContentPane(fondo);
        initComponents();
           table_muebles.setModel(new DefaultTableModel(
            new Object [][] {},
            new String [] {"ID", "Nombre", "Tipo", "Precio", "Stock", "IVA %"}
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });
        controlador = new MuebleControlador();
        cargarTabla();
        // Restricciones de entrada
        soloNumerosDecimal(text_precio);
        soloNumerosEntero(text_stock);
        soloNumerosDecimal(text_IVA); 
    }
 private void cargarTabla() {
        DefaultTableModel modelo = controlador.listar(table_muebles);
        table_muebles.setModel(modelo);
    }

    private boolean validarCampos() {
        if (text_nombre.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "El nombre es obligatorio", "Validación", JOptionPane.WARNING_MESSAGE);
            text_nombre.requestFocus();
            return false;
        }
        if (text_tipo.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "El tipo es obligatorio", "Validación", JOptionPane.WARNING_MESSAGE);
            text_tipo.requestFocus();
            return false;
        }
        if (text_precio.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "El precio es obligatorio", "Validación", JOptionPane.WARNING_MESSAGE);
            text_precio.requestFocus();
            return false;
        }
        if (text_stock.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "El stock es obligatorio", "Validación", JOptionPane.WARNING_MESSAGE);
            text_stock.requestFocus();
            return false;
        }
        if (text_IVA.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "El porcentaje de IVA es obligatorio", "Validación", JOptionPane.WARNING_MESSAGE);
            text_IVA.requestFocus();
            return false;
        }
        // Validar precio como número decimal
        try {
            Double.parseDouble(text_precio.getText().trim().replace(",", "."));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El precio debe ser un número válido (use punto para decimales)", "Validación", JOptionPane.WARNING_MESSAGE);
            text_precio.requestFocus();
            return false;
        }
        // Validar stock como entero positivo
        try {
            int stock = Integer.parseInt(text_stock.getText().trim());
            if (stock < 0) {
                JOptionPane.showMessageDialog(this, "El stock no puede ser negativo", "Validación", JOptionPane.WARNING_MESSAGE);
                text_stock.requestFocus();
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El stock debe ser un número entero", "Validación", JOptionPane.WARNING_MESSAGE);
            text_stock.requestFocus();
            return false;
        }
        // Validar IVA como número decimal no negativo
        try {
            double iva = Double.parseDouble(text_IVA.getText().trim().replace(",", "."));
            if (iva < 0) {
                JOptionPane.showMessageDialog(this, "El IVA no puede ser negativo", "Validación", JOptionPane.WARNING_MESSAGE);
                text_IVA.requestFocus();
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El IVA debe ser un número válido (use punto para decimales)", "Validación", JOptionPane.WARNING_MESSAGE);
            text_IVA.requestFocus();
            return false;
        }
        return true;
    }

    private void limpiarCampos() {
        text_nombre.setText("");
        text_tipo.setText("");
        text_precio.setText("");
        text_stock.setText("");
        text_IVA.setText("");
        text_buscar.setText("");
        idMuebleSeleccionado = -1;
    }

    private void soloNumerosDecimal(javax.swing.JTextField campo) {
        campo.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                String texto = campo.getText();
                if (!Character.isDigit(c) && c != '.' && c != KeyEvent.VK_BACK_SPACE && c != KeyEvent.VK_DELETE) {
                    e.consume();
                }
                if (c == '.' && texto.contains(".")) {
                    e.consume();
                }
            }
        });
    }

    private void soloNumerosEntero(javax.swing.JTextField campo) {
        campo.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c) && c != KeyEvent.VK_BACK_SPACE && c != KeyEvent.VK_DELETE) {
                    e.consume();
                }
            }
        });
    }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        text_buscar = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        table_muebles = new javax.swing.JTable();
        btn_buscar = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        text_nombre = new javax.swing.JTextField();
        text_tipo = new javax.swing.JTextField();
        text_precio = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        text_stock = new javax.swing.JTextField();
        text_IVA = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jMenuBar1 = new javax.swing.JMenuBar();
        btn_guardar = new javax.swing.JMenu();
        btn_actualizar = new javax.swing.JMenu();
        btn_eliminar = new javax.swing.JMenu();
        btn_salir = new javax.swing.JMenu();

        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setText("Ingrese un ID para buscar");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 30, -1, -1));
        getContentPane().add(text_buscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 30, 90, -1));

        table_muebles.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        table_muebles.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                table_mueblesMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(table_muebles);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 80, -1, 370));

        btn_buscar.setText("Buscar");
        btn_buscar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn_buscarMouseClicked(evt);
            }
        });
        getContentPane().add(btn_buscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 30, -1, -1));

        jLabel1.setText("tipo");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(22, 79, -1, -1));

        jLabel3.setText("precio");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(22, 124, -1, -1));

        jLabel4.setText("IVA");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 230, -1, -1));
        getContentPane().add(text_nombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(97, 36, 130, -1));
        getContentPane().add(text_tipo, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 80, 120, -1));
        getContentPane().add(text_precio, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 120, 120, -1));

        jLabel5.setText("nombre");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(24, 40, -1, -1));
        getContentPane().add(text_stock, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 180, 120, -1));
        getContentPane().add(text_IVA, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 230, 120, -1));

        jLabel6.setText("stock");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(22, 180, -1, -1));

        btn_guardar.setText("guardar");
        btn_guardar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn_guardarMouseClicked(evt);
            }
        });
        jMenuBar1.add(btn_guardar);

        btn_actualizar.setText("actualizar");
        btn_actualizar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn_actualizarMouseClicked(evt);
            }
        });
        jMenuBar1.add(btn_actualizar);

        btn_eliminar.setText("eliminar");
        btn_eliminar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn_eliminarMouseClicked(evt);
            }
        });
        jMenuBar1.add(btn_eliminar);

        btn_salir.setText("salir");
        btn_salir.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn_salirMouseClicked(evt);
            }
        });
        jMenuBar1.add(btn_salir);

        setJMenuBar(jMenuBar1);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_guardarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_guardarMouseClicked
              if (!validarCampos()) return;

        Mueble m = new Mueble();
        m.setNombre(text_nombre.getText().trim());
        m.setTipo(text_tipo.getText().trim());
        m.setPrecio(Double.parseDouble(text_precio.getText().trim().replace(",", ".")));
        m.setStock(Integer.parseInt(text_stock.getText().trim()));
        m.setIvaPorcentaje(Double.parseDouble(text_IVA.getText().trim().replace(",", ".")));

        boolean ok = controlador.guardar(m);
        if (ok) {
            JOptionPane.showMessageDialog(this, "Mueble guardado correctamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            limpiarCampos();
            cargarTabla();
        } else {
            JOptionPane.showMessageDialog(this, "Error al guardar el mueble", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_guardarMouseClicked

    private void btn_actualizarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_actualizarMouseClicked
      if (idMuebleSeleccionado == -1) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un mueble de la tabla", "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!validarCampos()) return;

        Mueble m = new Mueble();
        m.setIdMueble(idMuebleSeleccionado);
        m.setNombre(text_nombre.getText().trim());
        m.setTipo(text_tipo.getText().trim());
        m.setPrecio(Double.parseDouble(text_precio.getText().trim().replace(",", ".")));
        m.setStock(Integer.parseInt(text_stock.getText().trim()));
        m.setIvaPorcentaje(Double.parseDouble(text_IVA.getText().trim().replace(",", ".")));

        boolean ok = controlador.actualizar(m);
        if (ok) {
            JOptionPane.showMessageDialog(this, "Mueble actualizado correctamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            limpiarCampos();
            cargarTabla();
        } else {
            JOptionPane.showMessageDialog(this, "Error al actualizar el mueble", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_actualizarMouseClicked

    private void btn_eliminarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_eliminarMouseClicked
        if (idMuebleSeleccionado == -1) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un mueble de la tabla", "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "¿Está seguro de eliminar este mueble?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            boolean ok = controlador.eliminar(idMuebleSeleccionado);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Mueble eliminado correctamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                limpiarCampos();
                cargarTabla();
            } else {
                JOptionPane.showMessageDialog(this, "Error al eliminar el mueble", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_btn_eliminarMouseClicked

    private void btn_salirMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_salirMouseClicked
        this.dispose();
    }//GEN-LAST:event_btn_salirMouseClicked

    private void table_mueblesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_table_mueblesMouseClicked
         int fila = table_muebles.getSelectedRow();
        if (fila >= 0) {
            idMuebleSeleccionado = Integer.parseInt(table_muebles.getValueAt(fila, 0).toString());
            text_nombre.setText(table_muebles.getValueAt(fila, 1).toString());
            text_tipo.setText(table_muebles.getValueAt(fila, 2).toString());
            text_precio.setText(table_muebles.getValueAt(fila, 3).toString());
            text_stock.setText(table_muebles.getValueAt(fila, 4).toString());
            text_IVA.setText(table_muebles.getValueAt(fila, 5).toString());
        }
    }//GEN-LAST:event_table_mueblesMouseClicked

    private void btn_buscarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_buscarMouseClicked
       String texto = text_buscar.getText().trim();
        if (texto.isEmpty()) {
            cargarTabla();
            return;
        }
        try {
            int id = Integer.parseInt(texto);
            Mueble m = controlador.buscarPorId(id);
            if (m != null) {
                DefaultTableModel modelo = new DefaultTableModel();
                modelo.addColumn("ID");
                modelo.addColumn("Nombre");
                modelo.addColumn("Tipo");
                modelo.addColumn("Precio");
                modelo.addColumn("Stock");
                modelo.addColumn("IVA %");
                Object[] fila = {
                    m.getIdMueble(),
                    m.getNombre(),
                    m.getTipo(),
                    m.getPrecio(),
                    m.getStock(),
                    m.getIvaPorcentaje()
                };
                modelo.addRow(fila);
                table_muebles.setModel(modelo);
            } else {
                JOptionPane.showMessageDialog(this, "No se encontró mueble con ID " + id, "Búsqueda", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Ingrese un ID válido (número)", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_buscarMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenu btn_actualizar;
    private javax.swing.JButton btn_buscar;
    private javax.swing.JMenu btn_eliminar;
    private javax.swing.JMenu btn_guardar;
    private javax.swing.JMenu btn_salir;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable table_muebles;
    private javax.swing.JTextField text_IVA;
    private javax.swing.JTextField text_buscar;
    private javax.swing.JTextField text_nombre;
    private javax.swing.JTextField text_precio;
    private javax.swing.JTextField text_stock;
    private javax.swing.JTextField text_tipo;
    // End of variables declaration//GEN-END:variables
}
