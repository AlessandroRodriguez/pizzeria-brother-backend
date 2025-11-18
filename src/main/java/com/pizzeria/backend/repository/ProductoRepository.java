package com.pizzeria.backend.repository;

import com.pizzeria.backend.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    // NUEVO: buscar solo productos disponibles (disponible = true)
    List<Producto> findByDisponibleTrue();
}
