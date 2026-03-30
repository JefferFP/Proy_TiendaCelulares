package com.tienda.celulares.Servicio;

import com.tienda.celulares.Modelo.Cliente;
import com.tienda.celulares.Repositorio.ClienteRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ClienteServicio {
    @Autowired
    private ClienteRepositorio clienteRepositorio;

    // Guardar un nuevo cliente
    public Cliente guardarCliente(Cliente cliente) {
        return clienteRepositorio.save(cliente);
    }

    // Listar todos los clientes
    public List<Cliente> listarClientes() {
        return clienteRepositorio.findAll();
    }

    // Eliminar un cliente por su ID
    public boolean eliminarCliente(int idCliente) {
        if (clienteRepositorio.existsById(idCliente)) {
            clienteRepositorio.deleteById(idCliente);
            return true;
        }
        return false;
    }
}
