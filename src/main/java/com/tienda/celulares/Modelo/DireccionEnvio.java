package com.tienda.celulares.Modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "direccionenvio")
public class DireccionEnvio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Generación automática del ID
    @Column(name = "id_direccion") // Mapeo de la columna id_direccion
    private int idDireccion;

    @ManyToOne // Relación muchos a uno con la tabla Cliente
    @JoinColumn(name = "id_cliente", nullable = false) // Llave foránea id_cliente
    private Cliente cliente;

    @Column(name = "departamento", length = 100) // Longitud máxima 100
    private String departamento;

    @Column(name = "provincia", length = 100) // Longitud máxima 100
    private String provincia;

    @Column(name = "distrito", length = 100) // Longitud máxima 100
    private String distrito;

    @Column(name = "direccion", length = 255) // Longitud máxima 255
    private String direccion;

    // Constructor vacío
    public DireccionEnvio() {}

    // Constructor con parámetros
    public DireccionEnvio(Cliente cliente, String departamento, String provincia, String distrito, String direccion) {
        this.cliente = cliente;
        this.departamento = departamento;
        this.provincia = provincia;
        this.distrito = distrito;
        this.direccion = direccion;
    }

    // Getters y Setters
    public int getIdDireccion() {
        return idDireccion;
    }

    public void setIdDireccion(int idDireccion) {
        this.idDireccion = idDireccion;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public String getDistrito() {
        return distrito;
    }

    public void setDistrito(String distrito) {
        this.distrito = distrito;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
}