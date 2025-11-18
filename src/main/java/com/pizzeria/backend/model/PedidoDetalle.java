package com.pizzeria.backend.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "pedido_detalles")
public class PedidoDetalle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 🔥 RELACIÓN AL PEDIDO
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pedido_id")
    private Pedido pedido;

    // 🔥 DATOS DEL PRODUCTO
    private Long productoId;
    private String nombreProducto;

    // 🔥 CANTIDAD Y PRECIOS
    private Integer cantidad;
    private Double precioUnitario;
    private Double subtotal;

    // --------------------------------------------------
    // GENERAR SUBTOTAL AUTOMÁTICAMENTE
    // --------------------------------------------------
    @PrePersist
    @PreUpdate
    public void calcularSubtotal() {
        if (cantidad == null) cantidad = 1;
        if (precioUnitario == null) precioUnitario = 0.0;
        subtotal = cantidad * precioUnitario;
    }
}


