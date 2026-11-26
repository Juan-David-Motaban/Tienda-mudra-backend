package com.backend.tienda_mudra.controller;

import com.backend.tienda_mudra.dto.AuthResponse;
import com.backend.tienda_mudra.dto.LoginRequest;
import com.backend.tienda_mudra.model.Usuario;
import com.backend.tienda_mudra.repository.UsuarioRepository;
import com.backend.tienda_mudra.security.JwtUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "Autenticación", description = "Login, registro, validación y renovación de JWT")
public class AuthController {

    private final UsuarioRepository usuarioRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @PostMapping("/login")
    @Operation(summary = "Iniciar sesión y obtener token JWT")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
        var usuarioOpt = usuarioRepo.findByCorreoIgnoreCase(req.getCorreo());
        if (usuarioOpt.isEmpty() || !passwordEncoder.matches(req.getContrasena(), usuarioOpt.get().getContrasena())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("mensaje", "Correo o contraseña incorrectos."));
        }
        Usuario u = usuarioOpt.get();
        String token = jwtUtil.generarToken(u.getCorreo(), u.getRol(), u.getRun());
        return ResponseEntity.ok(new AuthResponse(token, u));
    }

    @PostMapping("/registro")
    @Operation(summary = "Registrar nuevo cliente")
    public ResponseEntity<?> registro(@RequestBody Usuario nuevo) {
        if (usuarioRepo.existsByRun(nuevo.getRun())) {
            return ResponseEntity.badRequest().body(Map.of("mensaje", "El RUN ya está registrado."));
        }
        if (usuarioRepo.existsByCorreoIgnoreCase(nuevo.getCorreo())) {
            return ResponseEntity.badRequest().body(Map.of("mensaje", "El correo ya está registrado."));
        }
        nuevo.setRol("Cliente"); // Siempre Cliente en registro público
        nuevo.setContrasena(passwordEncoder.encode(nuevo.getContrasena()));
        Usuario guardado = usuarioRepo.save(nuevo);
        String token = jwtUtil.generarToken(guardado.getCorreo(), guardado.getRol(), guardado.getRun());
        return ResponseEntity.status(HttpStatus.CREATED).body(new AuthResponse(token, guardado));
    }

    @GetMapping("/perfil")
    @Operation(summary = "Obtener usuario actual desde el token JWT y renovar token")
    public ResponseEntity<?> perfil(Authentication auth) {
        if (auth == null || !auth.isAuthenticated()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("mensaje", "Sesión expirada o inválida."));
        }
        return usuarioRepo.findByCorreoIgnoreCase(auth.getName())
                .<ResponseEntity<?>>map(u -> {
                    String nuevoToken = jwtUtil.generarToken(u.getCorreo(), u.getRol(), u.getRun());
                    return ResponseEntity.ok(new AuthResponse(nuevoToken, u));
                })
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }
}