package com.pizzeria.backend.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "comprobantes")
public class Comprobante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "pedido_id")
    private Pedido pedido;

    @Enumerated(EnumType.STRING)
    private Tipo tipo;

    private String ruc;

    private String nombreCliente;

    private double total;

    private LocalDateTime fecha;

    public enum Tipo {
        BOLETA,
        FACTURA
    }

    @PrePersist
    public void prePersist() {
        fecha = LocalDateTime.now();
    }
}
