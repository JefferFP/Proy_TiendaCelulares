package com.tienda.celulares.Controlador;

import com.tienda.celulares.Modelo.Producto;
import com.tienda.celulares.Modelo.Usuario;
import com.tienda.celulares.Servicio.ProductoServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;


@Controller
@RequestMapping("/carrito")
public class CarritoControlador {
    @Autowired
    private ProductoServicio productoServicio;

    @GetMapping
    public String mostrarCarrito(HttpSession session, Model model) {
        List<Producto> carrito = (List<Producto>) session.getAttribute("carrito");
        if (carrito == null) {
            carrito = new ArrayList<>();
            session.setAttribute("carrito", carrito);
        }

        BigDecimal total = BigDecimal.ZERO;
        for (Producto producto : carrito) {
            if (producto.getPrecio() != null) {
                BigDecimal totalPorProducto = producto.getPrecio().multiply(BigDecimal.valueOf(producto.getCantidad()));
                producto.setTotalPorProducto(totalPorProducto);
                total = total.add(totalPorProducto);
            }
        }

        DecimalFormat df = new DecimalFormat("#0.00");
        Usuario usuarioLogueado = (Usuario) session.getAttribute("usuarioLogueado");

        model.addAttribute("carrito", carrito);
        model.addAttribute("total", df.format(total.doubleValue()));
        model.addAttribute("usuarioLogueado", usuarioLogueado);

        return "carrito";
    }



    // Agregar un producto al carrito
    @PostMapping("/agregar")
    public String agregarProductoAlCarrito(@RequestParam("idProducto") int idProducto,
                                           HttpSession session) {
        List<Producto> carrito = (List<Producto>) session.getAttribute("carrito");
        if (carrito == null) {
            carrito = new ArrayList<>();
            session.setAttribute("carrito", carrito);
        }

        // Buscar si el producto ya está en el carrito
        boolean existe = false;
        for (Producto p : carrito) {
            if (p.getIdProducto() == idProducto) {
                p.setCantidad(p.getCantidad() + 1); // Incrementar la cantidad
                existe = true;
                break;
            }
        }

        // Si no está en el carrito, agregarlo
        if (!existe) {
            List<Producto> finalCarrito = carrito; // Referencia efectivamente final
            productoServicio.obtenerProductoPorId(idProducto).ifPresent(producto -> {
                producto.setCantidad(1); // Establecer la cantidad inicial
                finalCarrito.add(producto); // Modificar el contenido
            });
        }

        session.setAttribute("carrito", carrito); // Actualizar la sesión
        return "redirect:/carrito";
    }

    // Incrementar cantidad de un producto
    @PostMapping("/incrementar")
    public String incrementarProducto(@RequestParam("idProducto") int idProducto, HttpSession session) {
        List<Producto> carrito = (List<Producto>) session.getAttribute("carrito");
        if (carrito != null) {
            for (Producto p : carrito) {
                if (p.getIdProducto() == idProducto) {
                    p.setCantidad(p.getCantidad() + 1); // Incrementar la cantidad
                    break;
                }
            }
        }
        session.setAttribute("carrito", carrito); // Actualizar la sesión
        return "redirect:/carrito";
    }

    // Decrementar cantidad de un producto
    @PostMapping("/decrementar")
    public String decrementarProducto(@RequestParam("idProducto") int idProducto, HttpSession session) {
        List<Producto> carrito = (List<Producto>) session.getAttribute("carrito");
        if (carrito != null) {
            carrito.removeIf(p -> {
                if (p.getIdProducto() == idProducto) {
                    if (p.getCantidad() > 1) {
                        p.setCantidad(p.getCantidad() - 1);
                        return false;
                    }
                    return true; // Eliminar si la cantidad es 1
                }
                return false;
            });
        }
        session.setAttribute("carrito", carrito); // Actualizar la sesión
        return "redirect:/carrito";
    }

    // Eliminar un producto del carrito
    @PostMapping("/eliminar")
    public String eliminarProducto(@RequestParam("idProducto") int idProducto, HttpSession session) {
        List<Producto> carrito = (List<Producto>) session.getAttribute("carrito");
        if (carrito != null) {
            carrito.removeIf(p -> p.getIdProducto() == idProducto);
        }
        session.setAttribute("carrito", carrito); // Actualizar la sesión
        return "redirect:/carrito";
    }

    // Vaciar el carrito
    @PostMapping("/vaciar")
    public String vaciarCarrito(HttpSession session) {
        session.removeAttribute("carrito");
        return "redirect:/carrito";
    }
}