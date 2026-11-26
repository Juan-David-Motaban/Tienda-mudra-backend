package com.backend.tienda_mudra.repository;

import com.backend.tienda_mudra.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, String> {
    List<Producto> findByCategoriaIgnoreCase(String categoria);
}