package com.backend.tienda_mudra.controller;

import com.backend.tienda_mudra.model.Categoria;
import com.backend.tienda_mudra.repository.CategoriaRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.text.Normalizer;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/categorias")
@RequiredArgsConstructor
@Tag(name = "Categorías", description = "CRUD de categorías de productos")
public class CategoriaController {

    private final CategoriaRepository categoriaRepo;

    private String generarSlug(String texto) {
        return Normalizer.normalize(texto.trim().toLowerCase(), Normalizer.Form.NFD)
                .replaceAll("[\\p{InCombiningDiacriticalMarks}]", "")
                .replaceAll("[^a-z0-9]+", "-")
                .replaceAll("^-+|-+$", "");
    }

    @GetMapping
    @Operation(summary = "Listar todas las categorías")
    public List<Categoria> listar() {
        return categoriaRepo.findAll();
    }

    @PostMapping
    @Operation(summary = "Crear categoría (Solo Administrador)")
    public ResponseEntity<?> crear(@RequestBody Categoria req) {
        String id = (req.getId() != null && !req.getId().isBlank()) ? req.getId() : generarSlug(req.getNombre());
        if (categoriaRepo.existsById(id) || categoriaRepo.existsByNombreIgnoreCase(req.getNombre())) {
            return ResponseEntity.badRequest().body(Map.of("mensaje", "La categoría ya existe."));
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(categoriaRepo.save(new Categoria(id, req.getNombre().trim())));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar categoría (Solo Administrador)")
    public ResponseEntity<Categoria> actualizar(@PathVariable String id, @RequestBody Categoria req) {
        return categoriaRepo.findById(id).map(cat -> {
            cat.setNombre(req.getNombre().trim());
            return ResponseEntity.ok(categoriaRepo.save(cat));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar categoría (Solo Administrador)")
    public ResponseEntity<Void> eliminar(@PathVariable String id) {
        if (!categoriaRepo.existsById(id)) return ResponseEntity.notFound().build();
        categoriaRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}