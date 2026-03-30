package com.tienda.celulares.Modelo;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;

@Entity
@Table(name = "venta")
public class Venta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Generación automática del ID
    @Column(name = "id_venta")
    private int idVenta;

    @ManyToOne(fetch = FetchType.LAZY) // Relación muchos a uno con Cliente
    @JoinColumn(name = "id_cliente", nullable = false) // Llave foránea
    private Cliente cliente;

    @Column(name = "fecha", nullable = false, columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private Timestamp fecha;

    @Column(name = "total", nullable = false, precision = 10, scale = 2)
    private BigDecimal total;

    @Column(name = "envio_domicilio", nullable = false)
    private boolean envioDomicilio;

    @Transient // Este campo no se persiste en la base de datos
    private List<Producto> productos; // Lista de productos vendidos

    // Constructor vacío
    public Venta() {
    }

    // Constructor con parámetros
    public Venta(Cliente cliente, List<Producto> productos, boolean envioDomicilio) {
        this.cliente = cliente;
        this.productos = productos;
        this.envioDomicilio = envioDomicilio;
        this.total = calcularTotal(); // Calcular el total de la venta
        this.fecha = new Timestamp(System.currentTimeMillis());
    }

    // Método para calcular el total de la venta
    public BigDecimal calcularTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (Producto producto : productos) {
            total = total.add(producto.getPrecio().multiply(BigDecimal.valueOf(producto.getCantidad())));
        }
        return total;
    }

    // Getters y Setters
    public int getIdVenta() {
        return idVenta;
    }

    public void setIdVenta(int idVenta) {
        this.idVenta = idVenta;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Timestamp getFecha() {
        return fecha;
    }

    public void setFecha(Timestamp fecha) {
        this.fecha = fecha;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public boolean isEnvioDomicilio() {
        return envioDomicilio;
    }

    public void setEnvioDomicilio(boolean envioDomicilio) {
        this.envioDomicilio = envioDomicilio;
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public void setProductos(List<Producto> productos) {
        this.productos = productos;
    }
}
