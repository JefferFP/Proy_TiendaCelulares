package com.tienda.celulares.Controlador;

import com.tienda.celulares.Modelo.*;
import com.tienda.celulares.Servicio.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.servlet.http.HttpSession;
import java.text.SimpleDateFormat;
import java.util.Date;

import java.math.BigDecimal;
import java.util.List;

@Controller
public class ProcesarCompraControlador {

    @Autowired
    private VentaServicio ventaServicio;

    @Autowired
    private DetalleVentaServicio detalleVentaServicio;

    @Autowired
    private PagoServicio pagoServicio;

    @Autowired
    private DireccionEnvioServicio direccionEnvioServicio;

    @Autowired
    private ProductoServicio productoServicio;

    // Mostrar el formulario de compra
    @GetMapping("/realizarcompra")
    public String mostrarFormularioCompra(Model model, HttpSession session) {
        List<Producto> carrito = (List<Producto>) session.getAttribute("carrito");
        if (carrito == null || carrito.isEmpty()) {
            model.addAttribute("error", "El carrito está vacío.");
            return "carrito";
        }

        model.addAttribute("carrito", carrito);
        model.addAttribute("total", carrito.stream()
                .map(producto -> producto.getPrecio().multiply(BigDecimal.valueOf(producto.getCantidad())))
                .reduce(BigDecimal.ZERO, BigDecimal::add));
        return "realizarcompra";
    }

    @PostMapping("/procesarCompra")
    public String procesarCompra(HttpSession session, @ModelAttribute CompraDTO compraDTO, Model model) {
        // Obtener el carrito de la sesión
        List<Producto> carrito = (List<Producto>) session.getAttribute("carrito");

        if (carrito == null || carrito.isEmpty()) {
            model.addAttribute("error", "El carrito está vacío.");
            return "carrito";
        }

        try {
            // Obtener el cliente del usuario autenticado
            Usuario usuarioLogueado = (Usuario) session.getAttribute("usuarioLogueado");
            if (usuarioLogueado == null) {
                return "redirect:/login";
            }
            Cliente cliente = usuarioLogueado.getCliente();

            // Registrar dirección de envío
            DireccionEnvio direccionEnvio = new DireccionEnvio(
                    cliente,
                    compraDTO.getDepartamento(),
                    compraDTO.getProvincia(),
                    compraDTO.getDistrito(),
                    compraDTO.getDireccion()
            );
            DireccionEnvio direccionGuardada = direccionEnvioServicio.guardarDireccionEnvio(direccionEnvio);

            // Crear la venta
            Venta venta = new Venta(cliente, carrito, true);
            Venta ventaGuardada = ventaServicio.guardarVenta(venta);

            // Guardar los detalles de la venta y actualizar stock
            BigDecimal total = BigDecimal.ZERO;
            for (Producto producto : carrito) {
                DetalleVenta detalleVenta = new DetalleVenta(
                        ventaGuardada,
                        producto,
                        producto.getCantidad(),
                        producto.getPrecio()
                );
                detalleVentaServicio.guardarDetalleVenta(detalleVenta);

                // Calcular total
                BigDecimal totalPorProducto = producto.getPrecio().multiply(BigDecimal.valueOf(producto.getCantidad()));
                total = total.add(totalPorProducto);

                // Actualizar stock
                productoServicio.actualizarStock(producto.getIdProducto(), producto.getCantidad());
            }

            // Procesar pago
            Pago pago = new Pago(
                    ventaGuardada,
                    compraDTO.getCardNumber(),
                    compraDTO.getExpiryDate(),
                    compraDTO.getCvv(),
                    1,
                    false
            );
            pagoServicio.procesarPago(pago);

            // Guardar los datos necesarios en la sesión para el PDF
            session.setAttribute("direccionEnvio", direccionGuardada);
            session.setAttribute("carrito", carrito);
            session.setAttribute("total", total);

            // Generar y guardar la fecha actual en la sesión
            SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm");
            String fechaCompra = formatter.format(new Date());
            session.setAttribute("fechaCompra", fechaCompra);

            // Pasar datos al modelo para la vista
            model.addAttribute("cliente", cliente);
            model.addAttribute("direccionEnvio", direccionGuardada);
            model.addAttribute("carrito", carrito);
            model.addAttribute("total", total);
            model.addAttribute("fechaCompra", fechaCompra);

            return "compra_exitosa";

        } catch (Exception e) {
            model.addAttribute("error", "Ocurrió un error al procesar la compra: " + e.getMessage());
            return "realizarcompra";
        }
    }
}