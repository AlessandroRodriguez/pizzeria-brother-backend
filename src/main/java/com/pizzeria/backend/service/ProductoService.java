package com.pizzeria.backend.service;

import com.pizzeria.backend.model.Producto;
import com.pizzeria.backend.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    public List<Producto> listar() {
        return productoRepository.findAll();
    }

    public Producto registrar(Producto p) {
        return productoRepository.save(p);
    }

    // NUEVO: listar solo productos disponibles
    public List<Producto> listarDisponibles() {
        return productoRepository.findByDisponibleTrue();
    }
}
