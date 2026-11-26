package com.backend.tienda_mudra.controller;

import com.backend.tienda_mudra.model.Producto;
import com.backend.tienda_mudra.repository.ProductoRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/productos")
@RequiredArgsConstructor
@Tag(name = "Productos", description = "CRUD de catálogo de productos")
public class ProductoController {

    private final ProductoRepository productoRepo;

    @GetMapping
    @Operation(summary = "Listar todos los productos")
    public List<Producto> listar() {
        return productoRepo.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener producto por ID")
    public ResponseEntity<Producto> obtener(@PathVariable String id) {
        return productoRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Crear producto (Solo Administrador)")
    public ResponseEntity<?> crear(@RequestBody Producto producto) {
        if (productoRepo.existsById(producto.getId())) {
            return ResponseEntity.badRequest().body(Map.of("mensaje", "Ya existe un producto con ese código."));
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(productoRepo.save(producto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar producto (Solo Administrador)")
    public ResponseEntity<Producto> actualizar(@PathVariable String id, @RequestBody Producto datos) {
        return productoRepo.findById(id).map(existente -> {
            datos.setId(id);
            return ResponseEntity.ok(productoRepo.save(datos));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar producto (Solo Administrador)")
    public ResponseEntity<Void> eliminar(@PathVariable String id) {
        if (!productoRepo.existsById(id)) return ResponseEntity.notFound().build();
        productoRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}