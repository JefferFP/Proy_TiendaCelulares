package com.tienda.celulares.Modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "pago")
public class Pago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Generación automática del ID
    @Column(name = "id_pago")
    private int idPago;

    @ManyToOne // Relación muchos a uno con la tabla Venta
    @JoinColumn(name = "id_venta", nullable = false) // Llave foránea no nula
    private Venta venta;

    @Column(name = "numero_tarjeta", length = 20, nullable = true)
    private String numeroTarjeta;

    @Column(name = "fecha_expiracion", length = 5, nullable = true)
    private String fechaExpiracion;

    @Column(name = "cvv", length = 4, nullable = true)
    private String cvv;

    @Column(name = "cuotas", nullable = false, columnDefinition = "int default 1")
    private int cuotas = 1; // Valor predeterminado

    @Column(name = "pago_diferido", nullable = false, columnDefinition = "boolean default false")
    private boolean pagoDiferido = false; // Valor predeterminado

    // Constructor vacío
    public Pago() {
    }

    // Constructor con parámetros
    public Pago(Venta venta, String numeroTarjeta, String fechaExpiracion, String cvv, int cuotas, boolean pagoDiferido) {
        this.venta = venta;
        this.numeroTarjeta = numeroTarjeta;
        this.fechaExpiracion = fechaExpiracion;
        this.cvv = cvv;
        this.cuotas = cuotas;
        this.pagoDiferido = pagoDiferido;
    }

    // Getters y Setters
    public int getIdPago() {
        return idPago;
    }

    public void setIdPago(int idPago) {
        this.idPago = idPago;
    }

    public Venta getVenta() {
        return venta;
    }

    public void setVenta(Venta venta) {
        this.venta = venta;
    }

    public String getNumeroTarjeta() {
        return numeroTarjeta;
    }

    public void setNumeroTarjeta(String numeroTarjeta) {
        this.numeroTarjeta = numeroTarjeta;
    }

    public String getFechaExpiracion() {
        return fechaExpiracion;
    }

    public void setFechaExpiracion(String fechaExpiracion) {
        this.fechaExpiracion = fechaExpiracion;
    }

    public String getCvv() {
        return cvv;
    }

    public void setCvv(String cvv) {
        this.cvv = cvv;
    }

    public int getCuotas() {
        return cuotas;
    }

    public void setCuotas(int cuotas) {
        this.cuotas = cuotas;
    }

    public boolean isPagoDiferido() {
        return pagoDiferido;
    }

    public void setPagoDiferido(boolean pagoDiferido) {
        this.pagoDiferido = pagoDiferido;
    }
}