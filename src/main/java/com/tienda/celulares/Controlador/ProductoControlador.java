package com.tienda.celulares.Controlador;

import com.tienda.celulares.Modelo.Producto;
import com.tienda.celulares.Servicio.ProductoServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/productos")

public class ProductoControlador {
    @Autowired
    private ProductoServicio productoService;

    // Listar productos
    @GetMapping
    public String listarProductos(Model model) {
        List<Producto> productos = productoService.obtenerProductos();
        model.addAttribute("productos", productos);
        return "celulares"; // Vista donde se muestran los productos
    }

    // Agregar un producto (formulario)
    @GetMapping("/nuevo")
    public String mostrarFormularioAgregarProducto(Model model) {
        model.addAttribute("producto", new Producto());
        return "formulario_producto"; // Vista del formulario
    }

    // Procesar el formulario de agregar producto
    @PostMapping("/guardar")
    public String agregarProducto(@ModelAttribute Producto producto) {
        productoService.agregarProducto(producto);
        return "redirect:/productos";
    }

    // Eliminar un producto
    @GetMapping("/eliminar/{id}")
    public String eliminarProducto(@PathVariable int id) {
        productoService.eliminarProducto(id);
        return "redirect:/productos";
    }
}

