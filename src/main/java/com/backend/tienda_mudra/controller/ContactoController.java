package com.backend.tienda_mudra.controller;

import com.backend.tienda_mudra.model.MensajeContacto;
import com.backend.tienda_mudra.repository.MensajeContactoRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/contacto")
@RequiredArgsConstructor
@Tag(name = "Contacto", description = "Mensajes de contacto de clientes")
public class ContactoController {

    private final MensajeContactoRepository contactoRepo;

    @GetMapping
    @Operation(summary = "Listar mensajes de contacto (Solo Administrador)")
    public List<MensajeContacto> listar() {
        return contactoRepo.findAllByOrderByIdDesc();
    }

    @PostMapping
    @Operation(summary = "Enviar mensaje de contacto (Público)")
    public ResponseEntity<MensajeContacto> enviar(@RequestBody MensajeContacto mensaje) {
        if (mensaje.getFecha() == null) {
            mensaje.setFecha(Instant.now().toString());
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(contactoRepo.save(mensaje));
    }
}