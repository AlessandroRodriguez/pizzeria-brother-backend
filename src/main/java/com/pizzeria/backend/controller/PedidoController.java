package com.pizzeria.backend.controller;

import com.pizzeria.backend.dto.PedidoRequest;
import com.pizzeria.backend.model.Pedido;
import com.pizzeria.backend.service.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
@CrossOrigin(origins = "*")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    // -----------------------------------------------------
    // LISTAR TODOS LOS PEDIDOS
    // -----------------------------------------------------
    @GetMapping
    public List<Pedido> listar() {
        return pedidoService.listar();
    }

    // -----------------------------------------------------
    // REGISTRAR PEDIDO (MESERO) usando DTO PedidoRequest
    // -----------------------------------------------------
    @PostMapping
    public Pedido registrar(@RequestBody PedidoRequest req) {
        return pedidoService.registrarDesdeRequest(req);
    }

    // -----------------------------------------------------
    // LISTAR PEDIDOS POR ESTADO (COCINA / CAJERO)
    // Ej: /api/pedidos/estado?estado=PENDIENTE
    // -----------------------------------------------------
    @GetMapping("/estado")
    public List<Pedido> listarPorEstado(@RequestParam Pedido.Estado estado) {
        return pedidoService.listarPorEstado(estado);
    }

    // -----------------------------------------------------
    // LISTAR PEDIDOS PENDIENTES (CAJERO)
    // -----------------------------------------------------
    @GetMapping("/pendientes")
    public List<Pedido> listarPendientes() {
        return pedidoService.listarPorEstado(Pedido.Estado.PENDIENTE);
    }

    // -----------------------------------------------------
    // CAMBIAR ESTADO DE PEDIDO (COCINA)
    // Ej: /api/pedidos/5/estado?estado=PREPARACION
    // -----------------------------------------------------
    @PutMapping("/{id}/estado")
    public Pedido cambiarEstado(
            @PathVariable Long id,
            @RequestParam Pedido.Estado estado
    ) {
        return pedidoService.cambiarEstado(id, estado);
    }

    // -----------------------------------------------------
    // COBRAR PEDIDO (CAJERO → pasa a PAGADO y libera mesa)
    // -----------------------------------------------------
    @PutMapping("/cobrar/{id}")
    public Pedido cobrar(@PathVariable Long id) {
        return pedidoService.cambiarEstado(id, Pedido.Estado.PAGADO);
    }

    // -----------------------------------------------------
    // LISTAR PEDIDOS POR MESA (HISTORIAL)
    // -----------------------------------------------------
    @GetMapping("/mesa/{mesaId}")
    public List<Pedido> listarPorMesa(@PathVariable Long mesaId) {
        return pedidoService.listarPorMesa(mesaId);
    }

}

