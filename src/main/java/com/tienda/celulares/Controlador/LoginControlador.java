package com.tienda.celulares.Controlador;

import com.tienda.celulares.Modelo.Usuario;
import com.tienda.celulares.Servicio.UsuarioServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;
@Controller
public class LoginControlador {
    @Autowired
    private UsuarioServicio usuarioService;

    // Mostrar la página de login
    @GetMapping("/login")
    public String mostrarLogin() {
        return "auth"; // auth.html
    }

    // Manejar el login
    @PostMapping("/login")
    public String procesarLogin(@RequestParam("username") String username,
                                @RequestParam("password") String password,
                                HttpSession session, Model model) {
        // Validar el usuario
        Usuario usuario = usuarioService.validarUsuario(username, password);

        if (usuario != null) {
            // Si las credenciales son correctas, guardar el usuario en la sesión
            session.setAttribute("usuarioLogueado", usuario);

            // Redirigir a la página principal
            return "redirect:/"; // index.html o index.jsp
        } else {
            // Si las credenciales son incorrectas, mostrar error
            model.addAttribute("error", "Usuario o contraseña incorrectos.");
            return "auth"; // auth.html o auth.jsp
        }
    }

    // Cerrar sesión
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate(); // Invalidar la sesión
        return "redirect:/login"; // Redirigir a la página de login
    }
}


