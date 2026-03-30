package com.tienda.celulares.Controlador;

import com.itextpdf.io.image.ImageData;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Image;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.property.UnitValue;
import com.tienda.celulares.Modelo.Cliente;
import com.tienda.celulares.Modelo.DireccionEnvio;
import com.tienda.celulares.Modelo.Producto;
import com.tienda.celulares.Modelo.Usuario;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@Controller
public class PDFControlador {

    @GetMapping("/generarPDF")
    public void generarPDF(HttpServletResponse response, HttpSession session) throws IOException {
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=compra_exitosa.pdf");

        try {
            // Validar datos de la sesión
            Usuario usuarioLogueado = (Usuario) session.getAttribute("usuarioLogueado");
            DireccionEnvio direccionEnvio = (DireccionEnvio) session.getAttribute("direccionEnvio");
            List<Producto> carrito = (List<Producto>) session.getAttribute("carrito");
            String fechaCompra = (String) session.getAttribute("fechaCompra");
            BigDecimal total = (BigDecimal) session.getAttribute("total");

            if (usuarioLogueado == null || direccionEnvio == null || carrito == null || fechaCompra == null || total == null) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Datos incompletos para generar el PDF.");
                return;
            }

            Cliente cliente = usuarioLogueado.getCliente();

            // Crear el PDF
            try (PdfWriter writer = new PdfWriter(response.getOutputStream());
                 com.itextpdf.kernel.pdf.PdfDocument pdfDoc = new com.itextpdf.kernel.pdf.PdfDocument(writer);
                 Document document = new Document(pdfDoc)) {

                // Agregar el logo
                String logoPath = "src/main/resources/static/img/logocelu.png";
                ImageData logo = ImageDataFactory.create(logoPath);
                Image logoImage = new Image(logo).scaleToFit(100, 50).setHorizontalAlignment(com.itextpdf.layout.property.HorizontalAlignment.CENTER);
                document.add(logoImage);

                // Título del documento
                document.add(new Paragraph("Resumen de tu Compra").setBold().setFontSize(16).setMarginBottom(10));

                // Datos del Cliente
                document.add(new Paragraph("Datos del Cliente:").setBold());
                document.add(new Paragraph("Nombre: " + cliente.getNombre()));
                document.add(new Paragraph("Apellido: " + cliente.getApellido()));
                document.add(new Paragraph("Celular: " + cliente.getCelular()));
                document.add(new Paragraph("DNI: " + cliente.getDni()));

                // Dirección de Envío
                document.add(new Paragraph("Dirección de Envío:").setBold());
                document.add(new Paragraph("Departamento: " + direccionEnvio.getDepartamento()));
                document.add(new Paragraph("Provincia: " + direccionEnvio.getProvincia()));
                document.add(new Paragraph("Distrito: " + direccionEnvio.getDistrito()));
                document.add(new Paragraph("Dirección: " + direccionEnvio.getDireccion()));

                // Fecha de la Compra
                document.add(new Paragraph("Fecha de la Compra: " + fechaCompra));

                // Resumen de la Compra
                document.add(new Paragraph("Resumen de la Compra:").setBold());

                // Tabla para los productos
                Table table = new Table(4);
                table.addCell("Producto");
                table.addCell("Capacidad");
                table.addCell("Color");
                table.addCell("Precio Total");

                for (Producto producto : carrito) {
                    table.addCell(producto.getNombre());
                    table.addCell(producto.getCapacidad());
                    table.addCell(producto.getColor());
                    table.addCell(producto.getTotalPorProducto().toString() + " S/");
                }
                document.add(table);

                // Total
                document.add(new Paragraph("Total: S/ " + total.toString()).setBold().setFontSize(14));
            }

        } catch (Exception e) {
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error al generar el PDF.");
        }
    }
}
