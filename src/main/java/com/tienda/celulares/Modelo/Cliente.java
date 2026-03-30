package com.tienda.celulares.Modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "cliente")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Generación automática del ID
    @Column(name = "id_cliente") // Mapeo de la columna id_cliente
    private int idCliente;

    @Column(name = "nombre", length = 100, nullable = true) // Campo opcional con longitud máxima
    private String nombre;

    @Column(name = "apellido", length = 100, nullable = true)
    private String apellido;

    @Column(name = "celular", length = 20, nullable = true)
    private String celular;

    @Column(name = "email", length = 100, nullable = true)
    private String email;

    @Column(name = "dni", length = 20, nullable = true)
    private String dni;

    @Column(name = "necesita_factura", nullable = false) // Campo booleano con valor predeterminado 0
    private boolean necesitaFactura;

    // Constructor vacío
    public Cliente() {}

    // Constructor con parámetros
    public Cliente(String nombre, String apellido, String celular, String email, String dni, boolean necesitaFactura) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.celular = celular;
        this.email = email;
        this.dni = dni;
        this.necesitaFactura = necesitaFactura;
    }

    // Getters y Setters
    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public boolean isNecesitaFactura() {
        return necesitaFactura;
    }

    public void setNecesitaFactura(boolean necesitaFactura) {
        this.necesitaFactura = necesitaFactura;
    }
}