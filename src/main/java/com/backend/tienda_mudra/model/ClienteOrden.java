package com.backend.tienda_mudra.model;

import jakarta.persistence.Embeddable;
import lombok.*;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClienteOrden {
    private String nombre;
    private String apellidos;
    private String correo;
    private String direccion;
    private String comuna;
    private String region;
    private String indicaciones;
}