package com.backend.tienda_mudra.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "mensajes_contacto")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MensajeContacto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String correo;

    @Column(length = 2000)
    private String mensaje;

    private String fecha;
}