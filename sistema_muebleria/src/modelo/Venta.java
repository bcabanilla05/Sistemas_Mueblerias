/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.time.LocalDate;

public class Venta {
    private int idVenta;
    private Cliente cliente;
    private Empleado empleado;
    private LocalDate fecha;
    private double subtotal;      // Nuevo: suma sin IVA
    private double ivaTotal;      // Nuevo: suma del IVA
    private double total;         // total final (subtotal + ivaTotal)

    public Venta() {}

    public Venta(int idVenta, Cliente cliente, Empleado empleado, LocalDate fecha, double subtotal, double ivaTotal, double total) {
        this.idVenta = idVenta;
        this.cliente = cliente;
        this.empleado = empleado;
        this.fecha = fecha;
        this.subtotal = subtotal;
        this.ivaTotal = ivaTotal;
        this.total = total;
    }

    // Getters y Setters
    public int getIdVenta() { return idVenta; }
    public void setIdVenta(int idVenta) { this.idVenta = idVenta; }
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
    public Empleado getEmpleado() { return empleado; }
    public void setEmpleado(Empleado empleado) { this.empleado = empleado; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public double getSubtotal() { return subtotal; }
    public void setSubtotal(double subtotal) { this.subtotal = subtotal; }
    public double getIvaTotal() { return ivaTotal; }
    public void setIvaTotal(double ivaTotal) { this.ivaTotal = ivaTotal; }
    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    @Override
    public String toString() {
        return "Venta{" + "idVenta=" + idVenta + ", fecha=" + fecha + ", subtotal=" + subtotal + ", iva=" + ivaTotal + ", total=" + total + '}';
    }
}