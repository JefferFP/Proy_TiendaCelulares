package com.tienda.celulares.Controlador;

import com.tienda.celulares.Modelo.Cliente;
import com.tienda.celulares.Servicio.ClienteServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/clientes")
public class ClienteControlador {
    @Autowired
    private ClienteServicio clienteServicio;

    // Mostrar la lista de clientes
    @GetMapping
    public String listarClientes(Model model) {
        List<Cliente> clientes = clienteServicio.listarClientes();
        model.addAttribute("clientes", clientes);
        return "clientes"; // clientes.html o clientes.jsp
    }

    // Mostrar el formulario para agregar un cliente
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevoCliente(Model model) {
        model.addAttribute("cliente", new Cliente());
        return "formularioCliente"; // formularioCliente.html o formularioCliente.jsp
    }

    // Guardar un nuevo cliente
    @PostMapping
    public String guardarCliente(@ModelAttribute("cliente") Cliente cliente) {
        clienteServicio.guardarCliente(cliente);
        return "redirect:/clientes"; // Redirigir a la lista de clientes
    }

    // Eliminar un cliente
    @GetMapping("/eliminar/{id}")
    public String eliminarCliente(@PathVariable("id") int idCliente) {
        clienteServicio.eliminarCliente(idCliente);
        return "redirect:/clientes"; // Redirigir a la lista de clientes
    }
}


