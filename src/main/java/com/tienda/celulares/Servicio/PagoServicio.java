package com.tienda.celulares.Servicio;

import com.tienda.celulares.Modelo.Pago;
import com.tienda.celulares.Repositorio.PagoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PagoServicio {

    @Autowired
    private PagoRepositorio pagoRepositorio;

    // Método para procesar un pago
    public Pago procesarPago(Pago pago) {
        return pagoRepositorio.save(pago);
    }

    // Método para obtener un pago por ID
    public Pago obtenerPagoPorId(int id) {
        return pagoRepositorio.findById(id).orElse(null);
    }

    // Método para eliminar un pago por ID
    public void eliminarPago(int id) {
        pagoRepositorio.deleteById(id);
    }
}