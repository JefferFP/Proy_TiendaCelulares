package com.tienda.celulares.Servicio;

import com.tienda.celulares.Modelo.Usuario;
import com.tienda.celulares.Repositorio.UsuarioRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsuarioServicio {
    @Autowired
    private UsuarioRepositorio usuarioRepository;

    // Guardar un usuario
    public Usuario registrarUsuario(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }
    // Método para validar usuario por nombre de usuario y contraseña
    public Usuario validarUsuario(String username, String password) {
        return usuarioRepository.findByUsernameAndPassword(username, password);
    }
}
