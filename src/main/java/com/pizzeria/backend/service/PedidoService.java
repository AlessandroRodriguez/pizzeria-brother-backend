package com.pizzeria.backend.service;

import com.pizzeria.backend.dto.PedidoRequest;
import com.pizzeria.backend.model.Mesa;
import com.pizzeria.backend.model.Pedido;
import com.pizzeria.backend.model.Pedido.Estado;
import com.pizzeria.backend.model.PedidoDetalle;
import com.pizzeria.backend.repository.MesaRepository;
import com.pizzeria.backend.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private MesaRepository mesaRepository;

    // ------------------------------------------------
    // LISTAR TODOS LOS PEDIDOS
    // ------------------------------------------------
    public List<Pedido> listar() {
        return pedidoRepository.findAll();
    }

    // ------------------------------------------------
    // REGISTRAR PEDIDO DESDE DTO (MESERO)
    // ------------------------------------------------
    public Pedido registrarDesdeRequest(PedidoRequest req) {

        // 1️⃣ Validar mesa
        if (req.getMesaId() == null) {
            throw new RuntimeException("mesaId es obligatorio");
        }

        Mesa mesa = mesaRepository.findById(req.getMesaId())
                .orElseThrow(() -> new RuntimeException("Mesa no encontrada"));

        // 2️⃣ Crear instancia Pedido
        Pedido pedido = new Pedido();
        pedido.setMesa(mesa);
        pedido.setEstado(Estado.PENDIENTE);

        // 3️⃣ Convertir items → PedidoDetalle
        List<PedidoDetalle> detalles = req.getItems().stream().map(item -> {
            PedidoDetalle d = new PedidoDetalle();
            d.setProductoId(item.getProductoId());
            d.setNombreProducto(item.getNombre());
            d.setCantidad(item.getCantidad());
            d.setPrecioUnitario(item.getPrecioUnitario());
            d.setPedido(pedido);
            return d;
        }).toList();

        pedido.setDetalles(detalles);

        // 4️⃣ Calcular total automáticamente
        double totalCalculado = detalles.stream()
                .mapToDouble(d -> d.getCantidad() * d.getPrecioUnitario())
                .sum();

        pedido.setTotal(totalCalculado);

        // 5️⃣ Guardar pedido en base de datos
        Pedido nuevo = pedidoRepository.save(pedido);

        // 6️⃣ Cambiar mesa a OCUPADA
        mesa.setEstado(Mesa.Estado.OCUPADA);
        mesaRepository.save(mesa);

        return nuevo;
    }

    // ------------------------------------------------
    // REGISTRAR PEDIDO USANDO OBJETO Pedido DIRECTO
    // (solo si viene formado correctamente)
    // ------------------------------------------------
    public Pedido registrar(Pedido pedido) {

        if (pedido.getMesa() == null || pedido.getMesa().getId() == null) {
            throw new RuntimeException("La mesa es obligatoria para crear un pedido.");
        }

        Mesa mesa = mesaRepository.findById(pedido.getMesa().getId())
                .orElseThrow(() -> new RuntimeException("Mesa no encontrada"));

        if (pedido.getEstado() == null) {
            pedido.setEstado(Estado.PENDIENTE);
        }

        // Asignar referencia a detalles
        if (pedido.getDetalles() != null) {
            for (PedidoDetalle detalle : pedido.getDetalles()) {
                detalle.setPedido(pedido);
            }
        }

        // Calcular total
        double total = pedido.getDetalles().stream()
                .mapToDouble(d -> d.getCantidad() * d.getPrecioUnitario())
                .sum();

        pedido.setTotal(total);

        Pedido nuevo = pedidoRepository.save(pedido);

        // Cambiar estado mesa
        mesa.setEstado(Mesa.Estado.OCUPADA);
        mesaRepository.save(mesa);

        return nuevo;
    }

    // ------------------------------------------------
    // LISTAR POR ESTADO (PENDIENTE, PREPARACION, LISTO, PAGADO…)
    // ------------------------------------------------
    public List<Pedido> listarPorEstado(Estado estado) {
        return pedidoRepository.findByEstado(estado);
    }

    // ------------------------------------------------
    // CAMBIAR ESTADO DEL PEDIDO (COCINA / CAJERO)
    // ------------------------------------------------
    public Pedido cambiarEstado(Long id, Estado nuevoEstado) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado"));

        pedido.setEstado(nuevoEstado);

        // Si se paga → liberar mesa
        if (nuevoEstado == Estado.PAGADO) {
            Mesa mesa = pedido.getMesa();
            mesa.setEstado(Mesa.Estado.DISPONIBLE);
            mesaRepository.save(mesa);
        }

        return pedidoRepository.save(pedido);
    }

    // ------------------------------------------------
    // LISTAR POR MESA (HISTORIAL)
    // ------------------------------------------------
    public List<Pedido> listarPorMesa(Long mesaId) {
        return pedidoRepository.findByMesaId(mesaId);
    }

    // ------------------------------------------------
    // LISTAR POR MESERO (cuando actives login)
    // ------------------------------------------------
    public List<Pedido> listarPorMesero(Long meseroId) {
        return pedidoRepository.findByMeseroId(meseroId);
    }
}

