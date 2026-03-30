package com.tienda.celulares.Servicio;

import com.tienda.celulares.Modelo.DireccionEnvio;
import com.tienda.celulares.Repositorio.DireccionEnvioRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DireccionEnvioServicio {

    @Autowired
    private DireccionEnvioRepositorio direccionEnvioRepository;

    public DireccionEnvio guardarDireccionEnvio(DireccionEnvio direccionEnvio) {
        return direccionEnvioRepository.save(direccionEnvio);
    }
}
