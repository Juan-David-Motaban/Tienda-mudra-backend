package com.backend.tienda_mudra.repository;

import com.backend.tienda_mudra.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, String> {
    boolean existsByNombreIgnoreCase(String nombre);
}