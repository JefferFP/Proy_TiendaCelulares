package com.tienda.celulares.Controlador;

import com.tienda.celulares.Modelo.Producto;
import com.tienda.celulares.Servicio.ProductoServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class DetalleProductoControlador {
    @Autowired
    private ProductoServicio productoServicio;

    // Mostrar los detalles de un producto
    @GetMapping("/detalleProducto")
    public String mostrarDetalleProducto(@RequestParam("id") int idProducto, Model model) {
        // Buscar el producto por ID
        Producto producto = productoServicio.obtenerProductoPorId(idProducto).orElse(null);

        if (producto != null) {
            model.addAttribute("producto", producto); // Añadir el producto al modelo
            return "detallecelular"; // Retorna el nombre de la vista (detalleProducto.html o .jsp)
        } else {
            return "redirect:/error"; // Redirigir a una página de error si el producto no existe
        }
    }
}

