package com.pizzeria.backend.controller;

import com.pizzeria.backend.model.Comprobante;
import com.pizzeria.backend.service.ComprobanteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comprobantes")
@CrossOrigin(origins = "*")
public class ComprobanteController {

    @Autowired
    private ComprobanteService comprobanteService;

    // Listar
    @GetMapping
    public List<Comprobante> listar() {
        return comprobanteService.listar();
    }

    // Registrar comprobante
    @PostMapping
    public Comprobante registrar(@RequestBody Comprobante c) {
        return comprobanteService.registrar(c);
    }
}
