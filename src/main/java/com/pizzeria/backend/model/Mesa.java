package com.pizzeria.backend.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "mesas")
public class Mesa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // número que ve el mesero (01, 02, 03, ...)
    private int numero;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Estado estado = Estado.DISPONIBLE;

    public enum Estado {
        DISPONIBLE,
        OCUPADA,
        RESERVADA
    }
}
