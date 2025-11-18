package com.pizzeria.backend.dto;

import lombok.Data;

import java.util.List;

@Data
public class PedidoRequest {

    // 🔥 ID de la mesa que recibe el pedido
    private Long mesaId;

    // (Opcional) Total enviado desde frontend
    // El backend siempre recalcula el total correctamente
    private Double total;

    // (Opcional) Id del mesero que registra el pedido
    // Útil cuando actives LOGIN
    private Long meseroId;

    // 🔥 Lista de productos que vienen del frontend
    private List<ItemRequest> items;

    @Data
    public static class ItemRequest {
        private Long productoId;     // ID del producto
        private String nombre;       // Nombre mostrado al cliente
        private Integer cantidad;    // Cantidad seleccionada
        private Double precioUnitario; // Precio de ese producto en ese momento
    }
}

