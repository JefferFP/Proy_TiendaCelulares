package com.tienda.celulares.Repositorio;

import com.tienda.celulares.Modelo.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepositorio extends JpaRepository<Usuario, Integer> {

    // Consulta  para validar usuario por nombre y contraseña
    @Query("SELECT u FROM Usuario u WHERE u.username = :username AND u.password = :password")
    Usuario findByUsernameAndPassword(String username, String password);
}
