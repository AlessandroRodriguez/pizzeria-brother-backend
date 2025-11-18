package com.pizzeria.backend.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    private String usuario;

    private String clave;

    @Enumerated(EnumType.STRING)
    private Rol rol;

    public enum Rol {
        MESERO,
        CAJERO,
        COCINA,
        GERENTE
    }
}
