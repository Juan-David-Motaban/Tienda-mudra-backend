package com.backend.tienda_mudra.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "productos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Producto {

    @Id
    @Column(length = 20)
    private String id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private Integer precio;

    private Integer precioOferta;

    @Column(nullable = false)
    private Integer stock;

    private Integer stockCritico;

    @Column(length = 1000)
    private String descripcion;

    private String material;

    @Column(length = 1000)
    private String img;

    @Column(nullable = false)
    private String categoria;
}