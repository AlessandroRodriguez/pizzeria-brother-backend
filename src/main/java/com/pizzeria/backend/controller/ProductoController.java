package com.pizzeria.backend.controller;

import com.pizzeria.backend.model.Producto;
import com.pizzeria.backend.service.ProductoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin("*")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    // LISTAR TODOS
    @GetMapping
    public List<Producto> listar() {
        return productoService.listar();
    }

    // REGISTRAR PRODUCTO
    @PostMapping
    public Producto registrar(@RequestBody Producto p) {
        return productoService.registrar(p);
    }

    // LISTAR SOLO PRODUCTOS DISPONIBLES
    @GetMapping("/disponibles")
    public List<Producto> listarDisponibles() {
        return productoService.listarDisponibles();
    }
}
