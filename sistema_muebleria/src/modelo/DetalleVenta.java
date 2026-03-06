/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class DetalleVenta {
    private int idDetalle;
    private Venta venta;
    private Mueble mueble;
    private int cantidad;
    private double subtotal;      // precio * cantidad (sin IVA)
    private double ivaMonto;       // Nuevo: monto de IVA para este detalle

    public DetalleVenta() {}

    public DetalleVenta(int idDetalle, Venta venta, Mueble mueble, int cantidad, double subtotal, double ivaMonto) {
        this.idDetalle = idDetalle;
        this.venta = venta;
        this.mueble = mueble;
        this.cantidad = cantidad;
        this.subtotal = subtotal;
        this.ivaMonto = ivaMonto;
    }

    // Getters y Setters
    public int getIdDetalle() { return idDetalle; }
    public void setIdDetalle(int idDetalle) { this.idDetalle = idDetalle; }
    public Venta getVenta() { return venta; }
    public void setVenta(Venta venta) { this.venta = venta; }
    public Mueble getMueble() { return mueble; }
    public void setMueble(Mueble mueble) { this.mueble = mueble; }
    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
    public double getSubtotal() { return subtotal; }
    public void setSubtotal(double subtotal) { this.subtotal = subtotal; }
    public double getIvaMonto() { return ivaMonto; }
    public void setIvaMonto(double ivaMonto) { this.ivaMonto = ivaMonto; }

    @Override
    public String toString() {
        return "DetalleVenta{" + "idDetalle=" + idDetalle + ", cantidad=" + cantidad + ", subtotal=" + subtotal + ", iva=" + ivaMonto + '}';
    }
}