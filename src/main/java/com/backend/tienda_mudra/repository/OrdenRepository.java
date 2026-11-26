package com.backend.tienda_mudra.repository;

import com.backend.tienda_mudra.model.Orden;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrdenRepository extends JpaRepository<Orden, String> {
    List<Orden> findByCliente_CorreoIgnoreCaseOrderByFechaDesc(String correo);
    List<Orden> findAllByOrderByFechaDesc();
}