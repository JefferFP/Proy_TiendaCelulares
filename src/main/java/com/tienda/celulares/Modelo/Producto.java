package com.tienda.celulares.Modelo;

import jakarta.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;

@Entity
@Table(name = "producto")
public class Producto implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_producto")
    private int idProducto;

    @Column(name = "nombre", length = 100, nullable = true)
    private String nombre;

    @Column(name = "precio", nullable = true, precision = 10, scale = 2)
    private BigDecimal precio;

    @Column(name = "stock", nullable = true)
    private int stock;

    @Column(name = "capacidad", length = 50, nullable = true)
    private String capacidad;

    @Column(name = "color", length = 50, nullable = true)
    private String color;

    @Column(name = "imagen_url", length = 255, nullable = true)
    private String imagenUrl;

    @Transient
    private int cantidad;

    @Transient
    private BigDecimal totalPorProducto; // Nuevo campo transitorio

    // Constructor vacío
    public Producto() {
    }

    // Constructor con parámetros
    public Producto(int idProducto, String nombre, BigDecimal precio, int stock, String capacidad, String color, String imagenUrl) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.capacidad = capacidad;
        this.color = color;
        this.imagenUrl = imagenUrl;
    }

    // Getters y Setters
    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(String capacidad) {
        this.capacidad = capacidad;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getImagenUrl() {
        return imagenUrl;
    }

    public void setImagenUrl(String imagenUrl) {
        this.imagenUrl = imagenUrl;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getTotalPorProducto() {
        return totalPorProducto;
    }

    public void setTotalPorProducto(BigDecimal totalPorProducto) {
        this.totalPorProducto = totalPorProducto;
    }
}
