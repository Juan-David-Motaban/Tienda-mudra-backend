package com.backend.tienda_mudra.controller;

import com.backend.tienda_mudra.dto.CrearOrdenRequest;
import com.backend.tienda_mudra.model.*;
import com.backend.tienda_mudra.repository.OrdenRepository;
import com.backend.tienda_mudra.repository.ProductoRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.*;

@RestController
@RequestMapping("/api/ordenes")
@RequiredArgsConstructor
@Tag(name = "Órdenes", description = "Gestión de compras, validación de stock y boletas")
public class OrdenController {

    private final OrdenRepository ordenRepo;
    private final ProductoRepository productoRepo;

    @GetMapping
    @Operation(summary = "Listar órdenes (Admin ve todas; Cliente ve las suyas)")
    public List<Orden> listar(Authentication auth) {
        boolean esAdmin = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMINISTRADOR"));
        if (esAdmin) {
            return ordenRepo.findAllByOrderByFechaDesc();
        }
        return ordenRepo.findByCliente_CorreoIgnoreCaseOrderByFechaDesc(auth.getName());
        }
    @PostMapping
    @Transactional
    @Operation(summary = "Registrar una nueva orden y descontar stock en SQLite")
    public ResponseEntity<?> crearOrden(@RequestBody CrearOrdenRequest req) {
        if (req.getCarrito() == null || req.getCarrito().isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("mensaje", "El carrito está vacío."));
        }

        List<ItemOrden> items = new ArrayList<>();
        int total = 0;

        for (var itemReq : req.getCarrito()) {
            Producto prod = productoRepo.findById(itemReq.getId()).orElse(null);
            if (prod == null || itemReq.getCant() == null || itemReq.getCant() < 1 || itemReq.getCant() > prod.getStock()) {
                return ResponseEntity.badRequest().body(Map.of("mensaje",
                        "Revisa la disponibilidad de " + (prod != null ? prod.getNombre() : itemReq.getId())));
            }
            int precioFinal = (prod.getPrecioOferta() != null && prod.getPrecioOferta() >= 0 && prod.getPrecioOferta() < prod.getPrecio())
                    ? prod.getPrecioOferta() : prod.getPrecio();

            items.add(ItemOrden.builder()
                    .productoId(prod.getId())
                    .nombre(prod.getNombre())
                    .precio(precioFinal)
                    .cantidad(itemReq.getCant())
                    .img(prod.getImg())
                    .build());

            total += precioFinal * itemReq.getCant();

            if (req.isExito()) {
                prod.setStock(prod.getStock() - itemReq.getCant());
                productoRepo.save(prod);
            }
        }

        var d = req.getDatos();
        String direccion = (d.getDepartamento() != null && !d.getDepartamento().isBlank())
                ? d.getCalle() + ", " + d.getDepartamento() : d.getCalle();

        String codigoOrden = "MUD-" + Long.toString(System.currentTimeMillis(), 36).toUpperCase()
                + "-" + UUID.randomUUID().toString().substring(0, 4).toUpperCase();

        Orden orden = Orden.builder()
                .id(codigoOrden)
                .fecha(Instant.now().toString())
                .estado(req.isExito() ? "Pagada" : "Pago rechazado")
                .cliente(ClienteOrden.builder()
                        .nombre(d.getNombre()).apellidos(d.getApellidos()).correo(d.getCorreo())
                        .direccion(direccion).comuna(d.getComuna()).region(d.getRegion())
                        .indicaciones(d.getIndicaciones() != null ? d.getIndicaciones() : "")
                        .build())
                .total(total)
                .build();

        for (ItemOrden item : items) {
            item.setOrden(orden);
        }
        orden.setItems(items);

        return ResponseEntity.status(HttpStatus.CREATED).body(ordenRepo.save(orden));
    }
}