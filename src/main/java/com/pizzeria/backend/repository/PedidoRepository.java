package com.pizzeria.backend.repository;

import com.pizzeria.backend.model.Pedido;
import com.pizzeria.backend.model.Pedido.Estado;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    // 🔥 Para que el Cajero vea pedidos según estado (PENDIENTE, LISTO, PAGADO)
    List<Pedido> findByEstado(Estado estado);

    // 🔥 Para que la Cocina vea todos los pedidos en preparación
    List<Pedido> findByEstadoIn(List<Estado> estados);

    // 🔥 Ver pedidos de una mesa específica (útil para ver historial)
    List<Pedido> findByMesaId(Long mesaId);

    // 🔥 Ver pedidos hechos por un mesero (cuando actives usuarios)
    List<Pedido> findByMeseroId(Long meseroId);

    // 🔥 Para obtener solo los pedidos del día
    List<Pedido> findByFechaBetween(java.time.LocalDateTime inicio,
                                    java.time.LocalDateTime fin);
}
