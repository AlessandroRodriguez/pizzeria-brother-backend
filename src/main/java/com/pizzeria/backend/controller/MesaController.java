package com.pizzeria.backend.controller;

import com.pizzeria.backend.model.Mesa;
import com.pizzeria.backend.service.MesaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mesas")
@CrossOrigin("*")
public class MesaController {

    private final MesaService mesaService;

    public MesaController(MesaService mesaService) {
        this.mesaService = mesaService;
    }

    // ✔ GET: listar todas las mesas
    @GetMapping
    public List<Mesa> listar() {
        return mesaService.listar();
    }

    // ✔ POST: registrar mesa
    @PostMapping
    public Mesa registrar(@RequestBody Mesa m) {
        return mesaService.registrar(m);
    }

    // ✔ GET: mesas disponibles
    @GetMapping("/disponibles")
    public List<Mesa> disponibles() {
        return mesaService.disponibles();
    }

    // ✔ PUT (NUEVO FORMATO): actualizar estado con endpoint correcto
    // Ejemplo:
    // PUT /api/mesas/5/estado?estado=OCUPADA
    @PutMapping("/{id}/estado")
    public Mesa actualizarEstadoConEndPointCorrecto(
            @PathVariable Long id,
            @RequestParam String estado
    ) {
        try {
            Mesa.Estado estadoEnum = Mesa.Estado.valueOf(estado.toUpperCase());
            return mesaService.actualizarEstado(id, estadoEnum);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Estado inválido. Usa: DISPONIBLE, OCUPADA o RESERVADA.");
        }
    }

    // ⭐ OPCIONAL PERO CONSERVADO: mantener tu método anterior de actualización
    // Ej: PUT /api/mesas/5?estado=OCUPADA
    @PutMapping("/{id}")
    public Mesa actualizarEstadoAntiguo(
            @PathVariable Long id,
            @RequestParam String estado
    ) {
        try {
            Mesa.Estado estadoEnum = Mesa.Estado.valueOf(estado.toUpperCase());
            return mesaService.actualizarEstado(id, estadoEnum);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Estado inválido. Usa: DISPONIBLE, OCUPADA o RESERVADA.");
        }
    }

    // ⭐ NUEVO: liberar mesa cuando el mesero sale sin hacer pedido
    // Ej: PUT /api/mesas/5/liberar
    @PutMapping("/{id}/liberar")
    public Mesa liberarMesa(@PathVariable Long id) {
        return mesaService.actualizarEstado(id, Mesa.Estado.DISPONIBLE);
    }

    // ✔ PUT: desocupar mesa cuando el cliente paga (estado = DISPONIBLE)
    // Ej: PUT /api/mesas/5/desocupar
    @PutMapping("/{id}/desocupar")
    public Mesa desocupar(@PathVariable Long id) {
        return mesaService.desocuparMesa(id);
    }

}
