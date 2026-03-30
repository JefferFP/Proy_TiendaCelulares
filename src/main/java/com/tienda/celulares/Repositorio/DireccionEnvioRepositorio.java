package com.tienda.celulares.Repositorio;

import com.tienda.celulares.Modelo.DireccionEnvio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DireccionEnvioRepositorio extends JpaRepository<DireccionEnvio, Integer> {
}
