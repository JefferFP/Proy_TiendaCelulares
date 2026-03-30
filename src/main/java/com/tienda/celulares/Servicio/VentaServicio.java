package com.tienda.celulares.Servicio;

import com.tienda.celulares.Modelo.Venta;
import com.tienda.celulares.Repositorio.VentaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class VentaServicio {

    @Autowired
    private VentaRepositorio ventaRepository;

    public Venta guardarVenta(Venta venta) {
        return ventaRepository.save(venta);
    }
}
