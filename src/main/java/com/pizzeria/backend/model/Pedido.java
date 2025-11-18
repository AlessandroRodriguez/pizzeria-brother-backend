package com.pizzeria.backend.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@Table(name = "pedidos")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 🔥 Mesa del pedido
    @ManyToOne
    @JoinColumn(name = "mesa_id", nullable = false)
    private Mesa mesa;

    // 🔥 Mesero que registra el pedido (opcional por ahora)
    @ManyToOne
    @JoinColumn(name = "mesero_id")
    private Usuario mesero;

    // 🔥 Estado del pedido
    @Enumerated(EnumType.STRING)
    private Estado estado;

    // 🔥 Fecha y hora del pedido
    private LocalDateTime fecha;

    // 🔥 Total del pedido
    private Double total;

    // 🔥 Lista de items (detalles)
    @OneToMany(
            mappedBy = "pedido",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<PedidoDetalle> detalles = new ArrayList<>();

    // --------------------------------------------------
    // ENUM DE ESTADOS DEL PEDIDO
    // --------------------------------------------------
    public enum Estado {
        PENDIENTE,      // Pedido acaba de ser enviado
        PREPARACION,    // Cocina lo está preparando
        LISTO,          // Cocina marcó como listo
        ENTREGADO,      // Mesero entregó al cliente
        PAGADO          // Cajero completó pago
    }

    // --------------------------------------------------
    // SE EJECUTA ANTES DE GUARDAR EL PEDIDO
    // --------------------------------------------------
    @PrePersist
    public void prePersist() {
        fecha = LocalDateTime.now();

        if (estado == null) {
            estado = Estado.PENDIENTE;
        }
    }

    // --------------------------------------------------
    // MÉTODO PARA AGREGAR DETALLES CON REFERENCIA
    // --------------------------------------------------
    public void addDetalle(PedidoDetalle detalle) {
        detalle.setPedido(this);
        detalles.add(detalle);
    }

    public void removeDetalle(PedidoDetalle detalle) {
        detalles.remove(detalle);
        detalle.setPedido(null);
    }
}

