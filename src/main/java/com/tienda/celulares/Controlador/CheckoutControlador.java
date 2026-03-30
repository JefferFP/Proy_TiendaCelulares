package com.tienda.celulares.Controlador;

import com.tienda.celulares.Modelo.CompraDTO;
import com.tienda.celulares.Modelo.Producto;
import com.tienda.celulares.Modelo.Usuario;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.servlet.http.HttpSession;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.util.List;

@Controller
public class CheckoutControlador {

    @PostMapping("/checkout")
    public String realizarCheckout(HttpSession session,Model model, RedirectAttributes redirectAttributes) {
        // Verificar si el usuario está autenticado
        Usuario usuarioLogueado = (Usuario) session.getAttribute("usuarioLogueado");
        if (usuarioLogueado == null) {
            // Pasar mensaje de error con RedirectAttributes
            redirectAttributes.addFlashAttribute("error", "Debes iniciar sesión para realizar la compra.");
            return "redirect:/login";
        }
        // Obtener el carrito de compras de la sesión
        List<Producto> carrito = (List<Producto>) session.getAttribute("carrito");

        // Verificar si el carrito está vacío
        if (carrito == null || carrito.isEmpty()) {
            // Pasar mensaje de error con RedirectAttributes
            redirectAttributes.addFlashAttribute("error", "El carrito está vacío. Agrega productos antes de realizar la compra.");
            return "redirect:/carrito";
        }

        // Calcular el total por producto y agregarlo al modelo
        carrito.forEach(producto -> {
            BigDecimal totalPorProducto = producto.getPrecio().multiply(BigDecimal.valueOf(producto.getCantidad()));
            producto.setTotalPorProducto(totalPorProducto); // Nuevo campo en el modelo
        });

        // Calcular el total general de la compra
        BigDecimal totalGeneral = carrito.stream()
                .map(producto -> producto.getPrecio().multiply(BigDecimal.valueOf(producto.getCantidad())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // Guardar el carrito y el total en el modelo
        model.addAttribute("carrito", carrito);
        model.addAttribute("total", totalGeneral);

        // Agregar el CompraDTO al modelo para la vista realizarcompra.html
        model.addAttribute("compraDTO", new CompraDTO());

        return "realizarcompra"; // Redirigir a la página de compra
    }
}
