package com.tienda.celulares.Servicio;

import com.tienda.celulares.Modelo.Producto;
import com.tienda.celulares.Repositorio.ProductoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoServicio {
    @Autowired
    private ProductoRepositorio productoRepository;

    public Producto actualizarStock(int idProducto, int cantidad) {
        Producto producto = productoRepository.findById(idProducto).orElse(null);
        if (producto != null) {
            producto.setStock(producto.getStock() - cantidad);
            return productoRepository.save(producto);
        }
        return null;
    }

    // Listar todos los productos
    public List<Producto> obtenerProductos() {
        return productoRepository.findAll();
    }

    // Agregar un nuevo producto
    public Producto agregarProducto(Producto producto) {
        return productoRepository.save(producto);
    }

    // Eliminar un producto por ID
    public void eliminarProducto(int idProducto) {
        productoRepository.deleteById(idProducto);
    }

    // Obtener un producto por ID
    public Optional<Producto> obtenerProductoPorId(int idProducto) {
        return productoRepository.findById(idProducto);
    }
}


