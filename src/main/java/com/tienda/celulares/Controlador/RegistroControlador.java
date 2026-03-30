package com.tienda.celulares.Controlador;

import com.tienda.celulares.Modelo.Cliente;
import com.tienda.celulares.Modelo.Usuario;
import com.tienda.celulares.Servicio.ClienteServicio;
import com.tienda.celulares.Servicio.UsuarioServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/registro")

public class RegistroControlador {
    @Autowired
    private ClienteServicio clienteService;

    @Autowired
    private UsuarioServicio usuarioService;

    // Procesar formulario de registro
    @PostMapping("/guardar")
    public String registrarUsuario(
            @RequestParam String nombre,
            @RequestParam String apellido,
            @RequestParam String celular,
            @RequestParam String email,
            @RequestParam String dni,
            @RequestParam String username,
            @RequestParam String password,
            Model model) {

        // Registrar cliente
        Cliente cliente = new Cliente();
        cliente.setNombre(nombre);
        cliente.setApellido(apellido);
        cliente.setCelular(celular);
        cliente.setEmail(email);
        cliente.setDni(dni);
        cliente.setNecesitaFactura(false); // valor por defecto

        Cliente clienteGuardado = clienteService.guardarCliente(cliente);

        if (clienteGuardado != null) {
            // Registrar usuario vinculado al cliente
            Usuario usuario = new Usuario();
            usuario.setCliente(clienteGuardado);
            usuario.setUsername(username);
            usuario.setPassword(password);

            Usuario usuarioGuardado = usuarioService.registrarUsuario(usuario);

            if (usuarioGuardado != null) {
                model.addAttribute("mensajeExito", "Registro exitoso.");
                return "auth"; // Redirigir a la página de login con éxito
            } else {
                model.addAttribute("mensajeError", "Error al registrar el usuario.");
            }
        } else {
            model.addAttribute("mensajeError", "Error al registrar el cliente.");
        }

        return "auth"; // Redirigir a la página de registro con error
    }
}
