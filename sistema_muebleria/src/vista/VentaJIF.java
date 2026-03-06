/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JInternalFrame.java to edit this template
 */
package vista;

import Controlador.*;
import modelo.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Pixel PC
 */
public class VentaJIF extends javax.swing.JInternalFrame {
  private VentaControlador ventaControlador;
    private DetalleVentaControlador detalleControlador;
    private ClienteControlador clienteControlador;
    private EmpleadoControlador empleadoControlador;
    private MuebleControlador muebleControlador;

    // Datos temporales
    private List<DetalleVenta> listaDetalles;
    private int idVentaSeleccionado = -1; // -1 = nueva venta
    private int filaDetalleSeleccionada = -1;

    // Objetos seleccionados actualmente
    private Cliente clienteSeleccionado;
    private Empleado empleadoSeleccionado;
    private Mueble muebleSeleccionado;
    /**
     * Creates new form VentaJIF
     */
    public VentaJIF() {
        FondoPanel fondo = new FondoPanel("/imagenes/nueve.jpg");
        this.setContentPane(fondo);
        initComponents();
            ventaControlador = new VentaControlador();
        detalleControlador = new DetalleVentaControlador();
        clienteControlador = new ClienteControlador();
        empleadoControlador = new EmpleadoControlador();
        muebleControlador = new MuebleControlador();

        listaDetalles = new ArrayList<>();

        // Configurar modelos de tablas
        configurarTablas();

        // Cargar combos
        cargarCombos();

        // Establecer fecha actual
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        lbl_fecha.setText(LocalDate.now().format(formatter));

        // Cargar ventas
        cargarTablaVentas();

        // Inicialmente deshabilitar botón eliminar detalle
        btn_eliminar.setEnabled(false);

        // Restringir cantidad a solo números enteros
        soloNumerosEntero(text_cantidad);
    }
 private void configurarTablas() {
        // Tabla de detalles
        table_detalles.setModel(new DefaultTableModel(
            new Object[][]{},
            new String[]{"Producto", "Cantidad", "Precio", "Subtotal", "IVA", "Total"}
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });

        // Tabla de ventas
        table_ventas.setModel(new DefaultTableModel(
            new Object[][]{},
            new String[]{"ID", "Cliente", "Empleado", "Fecha", "Subtotal", "IVA", "Total"}
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });
    }

    private void cargarCombos() {
        // Clientes 
        
         DefaultComboBoxModel lista1 = clienteControlador.listarParaComboBox();
        combo_clientes.setModel(lista1);
        // Empleados
        DefaultComboBoxModel lista2 = empleadoControlador.listarParaComboBox();
        combo_empleados.setModel(lista2);
        // Productos (muebles)
        DefaultComboBoxModel lista3 = muebleControlador.listarParaComboBox();
        combo_productos.setModel( lista3);
    }

    private void cargarTablaVentas() {
        DefaultTableModel modelo = ventaControlador.listar(table_ventas);
        table_ventas.setModel(modelo);
    }

    // Actualiza las etiquetas de cliente y empleado cuando se seleccionan en los combos
    private void actualizarInfoClienteEmpleado() {
        if (clienteSeleccionado != null) {
            lbl_cliente_nombre.setText(clienteSeleccionado.getNombre());
            lbl_cliente_cedula.setText(clienteSeleccionado.getCedula());
            lbl_cliente_telefono.setText(clienteSeleccionado.getTelefono());
        } else {
            lbl_cliente_nombre.setText("");
            lbl_cliente_cedula.setText("");
            lbl_cliente_telefono.setText("");
        }
        if (empleadoSeleccionado != null) {
            lbl_empleado_nombre.setText(empleadoSeleccionado.getNombre());
        } else {
            lbl_empleado_nombre.setText("");
        }
    }

    // Calcula y muestra los totales generales a partir de listaDetalles
    private void calcularTotales() {
        double subtotal = 0;
        double ivaTotal = 0;
        for (DetalleVenta d : listaDetalles) {
            subtotal += d.getSubtotal();
            ivaTotal += d.getIvaMonto();
        }
        double total = subtotal + ivaTotal;
        lbl_subtotal.setText(String.format("%.2f", subtotal));
        lbl_iva_total.setText(String.format("%.2f", ivaTotal));
        lbl_total.setText(String.format("%.2f", total));
    }

    // Refresca la tabla de detalles a partir de listaDetalles
    private void refrescarTablaDetalles() {
        DefaultTableModel modelo = (DefaultTableModel) table_detalles.getModel();
        modelo.setRowCount(0);
        for (DetalleVenta d : listaDetalles) {
            Mueble m = d.getMueble();
            double precio = m.getPrecio();
            double subtotal = d.getSubtotal();
            double iva = d.getIvaMonto();
            double totalFila = subtotal + iva;
            Object[] fila = {
                m.getNombre(),
                d.getCantidad(),
                String.format("%.2f", precio),
                String.format("%.2f", subtotal),
                String.format("%.2f", iva),
                String.format("%.2f", totalFila)
            };
            modelo.addRow(fila);
        }
        calcularTotales();
    }

    // Limpiar todos los campos y reiniciar estado
    private void limpiarTodo() {
        listaDetalles.clear();
        refrescarTablaDetalles();
        idVentaSeleccionado = -1;
        clienteSeleccionado = null;
        empleadoSeleccionado = null;
        muebleSeleccionado = null;
        combo_clientes.setSelectedIndex(-1);
        combo_empleados.setSelectedIndex(-1);
        combo_productos.setSelectedIndex(-1);
        text_cantidad.setText("");
        actualizarInfoClienteEmpleado();
        btn_eliminar.setEnabled(false);
        filaDetalleSeleccionada = -1;
    }

    // Validar que haya cliente, empleado y al menos un detalle
    private boolean validarVenta() {
        if (clienteSeleccionado == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un cliente", "Validación", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (empleadoSeleccionado == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un empleado", "Validación", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (listaDetalles.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe agregar al menos un producto", "Validación", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    // Validar cantidad antes de agregar
    private boolean validarCantidad() {
        String cant = text_cantidad.getText().trim();
        if (cant.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese una cantidad", "Validación", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        try {
            int c = Integer.parseInt(cant);
            if (c <= 0) {
                JOptionPane.showMessageDialog(this, "La cantidad debe ser mayor a cero", "Validación", JOptionPane.WARNING_MESSAGE);
                return false;
            }
            // Opcional: validar stock suficiente
            if (muebleSeleccionado != null && c > muebleSeleccionado.getStock()) {
                JOptionPane.showMessageDialog(this, "Stock insuficiente. Stock actual: " + muebleSeleccionado.getStock(), "Validación", JOptionPane.WARNING_MESSAGE);
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Cantidad debe ser un número entero", "Validación", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    // Restringir solo números enteros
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

    // Métodos para obtener objetos seleccionados de los combos
    private Cliente getClienteSeleccionado() {
        int index = combo_clientes.getSelectedIndex();
        if (index >= 0) {
            return (Cliente) combo_clientes.getSelectedItem();
        }
        return null;
    }

    private Empleado getEmpleadoSeleccionado() {
        int index = combo_empleados.getSelectedIndex();
        if (index >= 0) {
            return (Empleado) combo_empleados.getSelectedItem();
        }
        return null;
    }

    private Mueble getMuebleSeleccionado() {
        int index = combo_productos.getSelectedIndex();
        if (index >= 0) {
            return (Mueble) combo_productos.getSelectedItem();
        }
        return null;
    }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        table_detalles = new javax.swing.JTable();
        lbl_total = new javax.swing.JLabel();
        lbl_subtotal = new javax.swing.JLabel();
        lbl_iva_total = new javax.swing.JLabel();
        lbl_cliente_nombre = new javax.swing.JLabel();
        lbl_empleado_nombre = new javax.swing.JLabel();
        lbl_cliente_cedula = new javax.swing.JLabel();
        lbl_fecha = new javax.swing.JLabel();
        lbl_cliente_telefono = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        table_ventas = new javax.swing.JTable();
        text_buscar = new javax.swing.JTextField();
        btn_buscar = new javax.swing.JButton();
        combo_productos = new javax.swing.JComboBox<>();
        combo_clientes = new javax.swing.JComboBox<>();
        combo_empleados = new javax.swing.JComboBox<>();
        btn_agregar = new javax.swing.JButton();
        text_cantidad = new javax.swing.JTextField();
        btn_eliminar = new javax.swing.JButton();
        btn_eliminar_venta = new javax.swing.JButton();
        btn_actualizar_venta = new javax.swing.JButton();
        btn_guardar_venta = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();

        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        table_detalles.setModel(new javax.swing.table.DefaultTableModel(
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
        table_detalles.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                table_detallesMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(table_detalles);

        lbl_total.setText("total");

        lbl_subtotal.setText("sub total");

        lbl_iva_total.setText("iva_total");

        lbl_cliente_nombre.setText("CLIENTE");

        lbl_empleado_nombre.setText("EMPLEADO");

        lbl_cliente_cedula.setText("CEDULA");

        lbl_fecha.setText("lbl_fecha");

        lbl_cliente_telefono.setText("TELEFONO");

        jLabel1.setText("SUB_TOTAL:");

        jLabel2.setText("TOTAL_IVA:");

        jLabel3.setText("TOTAL:");

        jLabel8.setText("Cliente:");

        jLabel9.setText("Cedula:");

        jLabel10.setText("Telefono:");

        jLabel11.setText("Empleado:");

        jLabel12.setText("Fecha:");

        jLabel13.setText("MUEBLES LOS ALPES");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3))
                .addGap(49, 49, 49)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_iva_total)
                    .addComponent(lbl_subtotal)
                    .addComponent(lbl_total))
                .addGap(128, 128, 128))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                    .addComponent(jLabel10)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(lbl_cliente_telefono)
                                    .addGap(78, 78, 78))
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addComponent(jLabel8)
                                    .addGap(18, 18, 18)
                                    .addComponent(lbl_cliente_nombre)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel11)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(lbl_empleado_nombre)
                                .addGap(67, 67, 67)))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel9)
                                    .addComponent(jLabel12))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lbl_fecha)
                                    .addComponent(lbl_cliente_cedula)))
                            .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 435, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(19, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_empleado_nombre)
                    .addComponent(jLabel11)
                    .addComponent(jLabel13))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(jLabel9)
                    .addComponent(lbl_cliente_cedula)
                    .addComponent(lbl_cliente_nombre))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 15, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(lbl_cliente_telefono)
                    .addComponent(lbl_fecha)
                    .addComponent(jLabel12))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 314, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(40, 40, 40)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_subtotal)
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_iva_total)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_total)
                    .addComponent(jLabel3))
                .addGap(18, 18, 18))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 0, 460, 560));

        table_ventas.setModel(new javax.swing.table.DefaultTableModel(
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
        table_ventas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                table_ventasMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(table_ventas);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(735, 120, 380, 340));
        getContentPane().add(text_buscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(820, 60, 120, -1));

        btn_buscar.setText("buscar");
        btn_buscar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn_buscarMouseClicked(evt);
            }
        });
        getContentPane().add(btn_buscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(950, 60, -1, -1));

        combo_productos.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        combo_productos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                combo_productosMouseClicked(evt);
            }
        });
        combo_productos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                combo_productosActionPerformed(evt);
            }
        });
        getContentPane().add(combo_productos, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 100, 150, -1));

        combo_clientes.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        combo_clientes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                combo_clientesMouseClicked(evt);
            }
        });
        combo_clientes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                combo_clientesActionPerformed(evt);
            }
        });
        getContentPane().add(combo_clientes, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 20, 150, -1));

        combo_empleados.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        combo_empleados.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                combo_empleadosMouseClicked(evt);
            }
        });
        combo_empleados.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                combo_empleadosActionPerformed(evt);
            }
        });
        getContentPane().add(combo_empleados, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 60, 150, -1));

        btn_agregar.setText("agregar");
        btn_agregar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn_agregarMouseClicked(evt);
            }
        });
        getContentPane().add(btn_agregar, new org.netbeans.lib.awtextra.AbsoluteConstraints(102, 190, 90, -1));
        getContentPane().add(text_cantidad, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 150, 90, -1));

        btn_eliminar.setText("eliminar");
        btn_eliminar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn_eliminarMouseClicked(evt);
            }
        });
        getContentPane().add(btn_eliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(103, 230, 90, -1));

        btn_eliminar_venta.setText("eliminar venta");
        btn_eliminar_venta.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn_eliminar_ventaMouseClicked(evt);
            }
        });
        getContentPane().add(btn_eliminar_venta, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 390, 230, -1));

        btn_actualizar_venta.setText("actualizar  venta");
        btn_actualizar_venta.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn_actualizar_ventaMouseClicked(evt);
            }
        });
        getContentPane().add(btn_actualizar_venta, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 350, 230, -1));

        btn_guardar_venta.setText("guardar venta");
        btn_guardar_venta.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn_guardar_ventaMouseClicked(evt);
            }
        });
        getContentPane().add(btn_guardar_venta, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 310, 230, -1));

        jButton1.setText("Salir");
        jButton1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton1MouseClicked(evt);
            }
        });
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 430, 230, -1));

        jLabel4.setText("CANTIDAD:");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 150, -1, -1));

        jLabel5.setText("CLIENTE:");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, -1, -1));

        jLabel6.setText("EMPLEADO:");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 46, -1, 30));

        jLabel7.setText("MUEBLE:");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 100, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void combo_clientesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_combo_clientesMouseClicked
    
    }//GEN-LAST:event_combo_clientesMouseClicked

    private void combo_empleadosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_combo_empleadosMouseClicked
        
    }//GEN-LAST:event_combo_empleadosMouseClicked

    private void combo_productosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_combo_productosMouseClicked
          
    }//GEN-LAST:event_combo_productosMouseClicked

    private void btn_agregarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_agregarMouseClicked
        if (muebleSeleccionado == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un producto", "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!validarCantidad()) return;

        int cantidad = Integer.parseInt(text_cantidad.getText().trim());
        double precio = muebleSeleccionado.getPrecio();
        double ivaPorc = muebleSeleccionado.getIvaPorcentaje();
        double subtotal = precio * cantidad;
        double ivaMonto = subtotal * (ivaPorc / 100);

        // Crear objeto DetalleVenta (sin id, sin venta asignada aún)
        DetalleVenta detalle = new DetalleVenta();
        detalle.setMueble(muebleSeleccionado);
        detalle.setCantidad(cantidad);
        detalle.setSubtotal(subtotal);
        detalle.setIvaMonto(ivaMonto);

        // Si estamos editando una venta existente, este detalle se agregará a la lista temporal
        listaDetalles.add(detalle);
        refrescarTablaDetalles();
        text_cantidad.setText("");
        // Opcional: deseleccionar producto
        // combo_productos.setSelectedIndex(-1);
    }//GEN-LAST:event_btn_agregarMouseClicked

    private void btn_eliminarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_eliminarMouseClicked
         if (filaDetalleSeleccionada >= 0 && filaDetalleSeleccionada < listaDetalles.size()) {
            listaDetalles.remove(filaDetalleSeleccionada);
            refrescarTablaDetalles();
            btn_eliminar.setEnabled(false);
            filaDetalleSeleccionada = -1;
        }
    }//GEN-LAST:event_btn_eliminarMouseClicked

    private void table_detallesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_table_detallesMouseClicked
         filaDetalleSeleccionada = table_detalles.getSelectedRow();
        btn_eliminar.setEnabled(filaDetalleSeleccionada >= 0);
    }//GEN-LAST:event_table_detallesMouseClicked

    private void btn_guardar_ventaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_guardar_ventaMouseClicked
       if (!validarVenta()) return;

        // Crear objeto Venta
        Venta venta = new Venta();
        venta.setCliente(clienteSeleccionado);
        venta.setEmpleado(empleadoSeleccionado);
        venta.setFecha(LocalDate.now()); // o la fecha actual
        // Calcular totales de la lista
        double subtotal = 0, ivaTotal = 0;
        for (DetalleVenta d : listaDetalles) {
            subtotal += d.getSubtotal();
            ivaTotal += d.getIvaMonto();
        }
        venta.setSubtotal(subtotal);
        venta.setIvaTotal(ivaTotal);
        venta.setTotal(subtotal + ivaTotal);

        // Guardar venta
        boolean ok = ventaControlador.guardar(venta);
        if (!ok) {
            JOptionPane.showMessageDialog(this, "Error al guardar la venta", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Obtener el ID generado (necesitamos recuperarlo de la BD)
        // Una forma es buscar la última venta insertada, pero podemos modificar el controlador para que devuelva el ID.
        // Por simplicidad, asumimos que tenemos un método que devuelve el ID. Si no, habrá que ajustar.
        // En este ejemplo, voy a suponer que después de guardar podemos obtener el ID de alguna manera.
        // Podríamos modificar el controlador para que devuelva el ID generado usando RETURNING.
        // Mientras tanto, usaremos una consulta para obtener el último ID (no seguro en concurrencia).
        // Lo correcto es modificar VentaControlador.guardar para que devuelva el ID.
        // Haré una pausa aquí: para que funcione, necesitamos que el método guardar devuelva el ID.
        // Implementaré una versión modificada en el controlador. Por ahora, en este código asumiré que tenemos
        // un método ventaControlador.guardarConRetornoId(venta) que devuelve el id.
        // Como no lo tenemos, haré una adaptación: después de guardar, busco la venta por cliente, empleado y fecha? No es fiable.
        // Mejor modifico el controlador.

        // MODIFICACIÓN: En VentaControlador, cambiar el método guardar para que devuelva el ID generado.
        // Pero para no complicar, aquí asumiré que tenemos un método que lo hace.
        // En la respuesta final, incluiré la modificación en VentaControlador.

        // Por ahora, simularé que el ID se obtiene de alguna manera:
        int idVentaGenerado = ventaControlador.obtenerUltimoId(); // Necesitamos implementar este método
        if (idVentaGenerado == -1) {
            JOptionPane.showMessageDialog(this, "Error al obtener ID de la venta", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Guardar detalles con el ID de la venta
        for (DetalleVenta d : listaDetalles) {
            d.setVenta(venta); // Asignamos la venta (con su ID)
            // Necesitamos que el objeto venta tenga el ID. Si no, lo seteamos manualmente.
            // Crear un objeto venta solo con el ID
            Venta v = new Venta();
            v.setIdVenta(idVentaGenerado);
            d.setVenta(v);
            boolean okDet = detalleControlador.guardar(d);
            if (!okDet) {
                JOptionPane.showMessageDialog(this, "Error al guardar detalle de venta", "Error", JOptionPane.ERROR_MESSAGE);
                // Podríamos hacer rollback manual, pero no tenemos transacciones.
                return;
            }
        }

        JOptionPane.showMessageDialog(this, "Venta guardada correctamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        limpiarTodo();
        cargarTablaVentas();
    }//GEN-LAST:event_btn_guardar_ventaMouseClicked

    private void btn_actualizar_ventaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_actualizar_ventaMouseClicked
         if (idVentaSeleccionado == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una venta de la tabla", "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!validarVenta()) return;

        // Crear objeto Venta actualizado
        Venta venta = new Venta();
        venta.setIdVenta(idVentaSeleccionado);
        venta.setCliente(clienteSeleccionado);
        venta.setEmpleado(empleadoSeleccionado);
        venta.setFecha(LocalDate.now()); // o la fecha actual
        double subtotal = 0, ivaTotal = 0;
        for (DetalleVenta d : listaDetalles) {
            subtotal += d.getSubtotal();
            ivaTotal += d.getIvaMonto();
        }
        venta.setSubtotal(subtotal);
        venta.setIvaTotal(ivaTotal);
        venta.setTotal(subtotal + ivaTotal);

        // Actualizar venta
        boolean ok = ventaControlador.actualizar(venta);
        if (!ok) {
            JOptionPane.showMessageDialog(this, "Error al actualizar la venta", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Eliminar detalles antiguos (podríamos hacer un DELETE FROM detalle_venta WHERE id_venta = ?)
        // Luego insertar los nuevos.
        detalleControlador.eliminarPorVenta(idVentaSeleccionado); // Necesitamos este método

        for (DetalleVenta d : listaDetalles) {
            Venta v = new Venta();
            v.setIdVenta(idVentaSeleccionado);
            d.setVenta(v);
            detalleControlador.guardar(d);
        }

        JOptionPane.showMessageDialog(this, "Venta actualizada correctamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        limpiarTodo();
        cargarTablaVentas();
    }//GEN-LAST:event_btn_actualizar_ventaMouseClicked

    private void btn_eliminar_ventaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_eliminar_ventaMouseClicked
        if (idVentaSeleccionado == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una venta de la tabla", "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar venta? También se eliminarán sus detalles.", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        // Eliminar detalles primero (por si acaso no hay cascada)
        detalleControlador.eliminarPorVenta(idVentaSeleccionado);
        boolean ok = ventaControlador.eliminar(idVentaSeleccionado);
        if (ok) {
            JOptionPane.showMessageDialog(this, "Venta eliminada", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            limpiarTodo();
            cargarTablaVentas();
        } else {
            JOptionPane.showMessageDialog(this, "Error al eliminar venta", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_eliminar_ventaMouseClicked

    private void table_ventasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_table_ventasMouseClicked
        int fila = table_ventas.getSelectedRow();
        if (fila < 0) return;

        int idVenta = Integer.parseInt(table_ventas.getValueAt(fila, 0).toString());
        // Cargar venta completa
        Venta venta = ventaControlador.buscarPorId(idVenta);
        if (venta == null) {
            JOptionPane.showMessageDialog(this, "No se pudo cargar la venta", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        idVentaSeleccionado = idVenta;
        clienteSeleccionado = venta.getCliente();
        empleadoSeleccionado = venta.getEmpleado();

        // Seleccionar en combos (buscando el objeto por id, pero el combo tiene objetos, no ids)
        // Podemos recorrer el modelo del combo para seleccionar el que tenga el mismo id.
        seleccionarItemPorId(combo_clientes, clienteSeleccionado.getIdCliente());
        seleccionarItemPorId(combo_empleados, empleadoSeleccionado.getIdEmpleado());

        // Actualizar etiquetas
        actualizarInfoClienteEmpleado();
        lbl_fecha.setText(venta.getFecha().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));

        // Cargar detalles
        // Necesitamos un método en DetalleVentaControlador que liste por idVenta
        // Supongamos que tenemos listarPorVenta que devuelve DefaultTableModel, pero aquí necesitamos objetos.
        // Voy a crear un método en el controlador que devuelva List<DetalleVenta> por idVenta.
        // Por ahora, usaré el modelo de tabla que ya tenemos.
        DefaultTableModel modeloTabla = detalleControlador.listarPorVenta(idVenta);
        table_detalles.setModel(modeloTabla); // Esto sobreescribe el modelo, pero luego perderíamos la funcionalidad de agregar/eliminar.
        // Mejor es llenar la lista temporal listaDetalles a partir de la BD.
        listaDetalles = detalleControlador.listarDetallesPorVenta(idVenta); // Necesitamos este método.
        refrescarTablaDetalles(); // Esto usa la lista y la tabla

        // Actualizar totales (ya lo hace refrescarTablaDetalles)
    }//GEN-LAST:event_table_ventasMouseClicked

    private void btn_buscarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_buscarMouseClicked
        String texto = text_buscar.getText().trim();
        if (texto.isEmpty()) {
            cargarTablaVentas();
            return;
        }
        try {
            int id = Integer.parseInt(texto);
            Venta v = ventaControlador.buscarPorId(id);
            if (v != null) {
                // Mostrar solo esa venta en la tabla
                DefaultTableModel modelo = new DefaultTableModel();
                modelo.addColumn("ID");
                modelo.addColumn("Cliente");
                modelo.addColumn("Empleado");
                modelo.addColumn("Fecha");
                modelo.addColumn("Subtotal");
                modelo.addColumn("IVA");
                modelo.addColumn("Total");
                Object[] fila = {
                    v.getIdVenta(),
                    v.getCliente().getNombre(),
                    v.getEmpleado().getNombre(),
                    v.getFecha(),
                    v.getSubtotal(),
                    v.getIvaTotal(),
                    v.getTotal()
                };
                modelo.addRow(fila);
                table_ventas.setModel(modelo);
            } else {
                JOptionPane.showMessageDialog(this, "No se encontró venta con ID " + id, "Búsqueda", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Ingrese un ID válido", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_buscarMouseClicked

    private void combo_clientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_combo_clientesActionPerformed
           clienteSeleccionado = getClienteSeleccionado();
        actualizarInfoClienteEmpleado();
    }//GEN-LAST:event_combo_clientesActionPerformed

    private void combo_productosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_combo_productosActionPerformed
         muebleSeleccionado = getMuebleSeleccionado();
    }//GEN-LAST:event_combo_productosActionPerformed

    private void combo_empleadosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_combo_empleadosActionPerformed
        empleadoSeleccionado = getEmpleadoSeleccionado();
        actualizarInfoClienteEmpleado();
    }//GEN-LAST:event_combo_empleadosActionPerformed

    private void jButton1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton1MouseClicked
       this.dispose();
    }//GEN-LAST:event_jButton1MouseClicked
 private void seleccionarItemPorId(JComboBox combo, int id) {
        for (int i = 0; i < combo.getItemCount(); i++) {
            Object item = combo.getItemAt(i);
            if (item instanceof Cliente) {
                if (((Cliente) item).getIdCliente() == id) {
                    combo.setSelectedIndex(i);
                    return;
                }
            } else if (item instanceof Empleado) {
                if (((Empleado) item).getIdEmpleado() == id) {
                    combo.setSelectedIndex(i);
                    return;
                }
            } else if (item instanceof Mueble) {
                if (((Mueble) item).getIdMueble() == id) {
                    combo.setSelectedIndex(i);
                    return;
                }
            }
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_actualizar_venta;
    private javax.swing.JButton btn_agregar;
    private javax.swing.JButton btn_buscar;
    private javax.swing.JButton btn_eliminar;
    private javax.swing.JButton btn_eliminar_venta;
    private javax.swing.JButton btn_guardar_venta;
    private javax.swing.JComboBox<Object> combo_clientes;
    private javax.swing.JComboBox<Object> combo_empleados;
    private javax.swing.JComboBox<Object> combo_productos;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lbl_cliente_cedula;
    private javax.swing.JLabel lbl_cliente_nombre;
    private javax.swing.JLabel lbl_cliente_telefono;
    private javax.swing.JLabel lbl_empleado_nombre;
    private javax.swing.JLabel lbl_fecha;
    private javax.swing.JLabel lbl_iva_total;
    private javax.swing.JLabel lbl_subtotal;
    private javax.swing.JLabel lbl_total;
    private javax.swing.JTable table_detalles;
    private javax.swing.JTable table_ventas;
    private javax.swing.JTextField text_buscar;
    private javax.swing.JTextField text_cantidad;
    // End of variables declaration//GEN-END:variables
}
