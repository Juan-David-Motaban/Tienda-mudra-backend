package com.backend.tienda_mudra.controller;

import com.backend.tienda_mudra.model.Usuario;
import com.backend.tienda_mudra.repository.UsuarioRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
@Tag(name = "Usuarios", description = "CRUD de usuarios (Solo Administrador)")
public class UsuarioController {

    private final UsuarioRepository usuarioRepo;
    private final PasswordEncoder passwordEncoder;

    @GetMapping
    @Operation(summary = "Listar todos los usuarios")
    public List<Usuario> listar() {
        return usuarioRepo.findAll();
    }

    @PostMapping
    @Operation(summary = "Crear usuario con rol específico")
    public ResponseEntity<?> crear(@RequestBody Usuario usuario) {
        if (usuarioRepo.existsByRun(usuario.getRun())) {
            return ResponseEntity.badRequest().body(Map.of("mensaje", "El RUN ya existe."));
        }
        if (usuarioRepo.existsByCorreoIgnoreCase(usuario.getCorreo())) {
            return ResponseEntity.badRequest().body(Map.of("mensaje", "El correo ya existe."));
        }
        usuario.setContrasena(passwordEncoder.encode(usuario.getContrasena()));
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioRepo.save(usuario));
    }

    @PutMapping("/{run}")
    @Operation(summary = "Actualizar usuario existente")
    public ResponseEntity<Usuario> actualizar(@PathVariable String run, @RequestBody Usuario datos) {
        return usuarioRepo.findById(run).map(existente -> {
            existente.setNombre(datos.getNombre());
            existente.setApellidos(datos.getApellidos());
            existente.setCorreo(datos.getCorreo());
            existente.setFechaNacimiento(datos.getFechaNacimiento());
            existente.setRol(datos.getRol());
            existente.setRegion(datos.getRegion());
            existente.setComuna(datos.getComuna());
            existente.setDireccion(datos.getDireccion());
            if (datos.getContrasena() != null && !datos.getContrasena().isBlank()) {
                existente.setContrasena(passwordEncoder.encode(datos.getContrasena()));
            }
            return ResponseEntity.ok(usuarioRepo.save(existente));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{run}")
    @Operation(summary = "Eliminar usuario por RUN")
    public ResponseEntity<Void> eliminar(@PathVariable String run) {
        if (!usuarioRepo.existsById(run)) return ResponseEntity.notFound().build();
        usuarioRepo.deleteById(run);
        return ResponseEntity.noContent().build();
    }
}