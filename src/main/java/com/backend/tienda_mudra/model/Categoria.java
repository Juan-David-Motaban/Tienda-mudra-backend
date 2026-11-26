package com.backend.tienda_mudra.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "categorias")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Categoria {

    @Id
    @Column(length = 60)
    private String id; // Ej: "polerones"

    @Column(nullable = false, unique = true)
    private String nombre; // Ej: "Polerones"
}