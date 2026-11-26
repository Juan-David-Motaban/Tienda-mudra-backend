package com.backend.tienda_mudra.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "ordenes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Orden {

    @Id
    @Column(length = 40)
    private String id;

    @Column(nullable = false)
    private String fecha;

    @Column(nullable = false)
    private String estado;

    @Embedded
    private ClienteOrden cliente;

    @OneToMany(mappedBy = "orden", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<ItemOrden> items = new ArrayList<>();

    @Column(nullable = false)
    private Integer total;
}