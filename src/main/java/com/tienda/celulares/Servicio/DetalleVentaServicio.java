package com.tienda.celulares.Servicio;

import com.tienda.celulares.Modelo.DetalleVenta;
import com.tienda.celulares.Repositorio.DetalleVentaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DetalleVentaServicio {
    @Autowired
    private DetalleVentaRepositorio detalleVentaRepository;

    public DetalleVenta guardarDetalleVenta(DetalleVenta detalleVenta) {
        return detalleVentaRepository.save(detalleVenta);
    }
}
