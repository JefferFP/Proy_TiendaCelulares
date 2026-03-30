package com.tienda.celulares.Modelo;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "detalleventa")
public class DetalleVenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Generación automática del ID
    @Column(name = "id_detalle") // Mapeo de la columna
    private int idDetalle;

    @ManyToOne // Relación muchos a uno con la tabla Venta
    @JoinColumn(name = "id_venta", nullable = false) // Llave foránea
    private Venta venta;

    @ManyToOne // Relación muchos a uno con la tabla Producto
    @JoinColumn(name = "id_producto", nullable = false) // Llave foránea
    private Producto producto;

    @Column(name = "cantidad", nullable = false) // Columna obligatoria
    private int cantidad;

    @Column(name = "precio", nullable = false, precision = 10, scale = 2) // Usamos BigDecimal para precisión
    private BigDecimal precio;

    // Constructor vacío
    public DetalleVenta() {
    }

    // Constructor con parámetros
    public DetalleVenta(Venta venta, Producto producto, int cantidad, BigDecimal precio) {
        this.venta = venta;
        this.producto = producto;
        this.cantidad = cantidad;
        this.precio = precio;
    }

    // Getters y Setters
    public int getIdDetalle() {
        return idDetalle;
    }

    public void setIdDetalle(int idDetalle) {
        this.idDetalle = idDetalle;
    }

    public Venta getVenta() {
        return venta;
    }

    public void setVenta(Venta venta) {
        this.venta = venta;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }
}
