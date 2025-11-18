package com.pizzeria.backend.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "productos")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    @Enumerated(EnumType.STRING)
    private Categoria categoria;

    private double precio;

    private boolean disponible;

    public enum Categoria {
        ENTRADA,
        SEGUNDO,
        BEBIDA,
        POSTRE
    }
}
