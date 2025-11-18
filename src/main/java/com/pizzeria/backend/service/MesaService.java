package com.pizzeria.backend.service;

import com.pizzeria.backend.model.Mesa;
import com.pizzeria.backend.repository.MesaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MesaService {

    @Autowired
    private MesaRepository mesaRepository;

    // ------------------------------------------
    // MÉTODO BASE: obtener mesa por ID
    // ------------------------------------------
    private Mesa obtenerMesa(Long id) {
        return mesaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mesa no encontrada: " + id));
    }

    // ------------------------------------------
    // LISTAR TODAS LAS MESAS
    // ------------------------------------------
    public List<Mesa> listar() {
        return mesaRepository.findAll();
    }

    // ------------------------------------------
    // REGISTRAR NUEVA MESA
    // ------------------------------------------
    public Mesa registrar(Mesa m) {
        return mesaRepository.save(m);
    }

    // ------------------------------------------
    // LISTAR MESAS DISPONIBLES
    // ------------------------------------------
    public List<Mesa> disponibles() {
        return mesaRepository.findByEstado(Mesa.Estado.DISPONIBLE);
    }

    // ------------------------------------------
    // ACTUALIZAR ESTADO (Método RECOMENDADO)
    // Recibe ENUM directamente
    // ------------------------------------------
    public Mesa actualizarEstado(Long id, Mesa.Estado estado) {
        Mesa mesa = obtenerMesa(id);
        mesa.setEstado(estado);
        return mesaRepository.save(mesa);
    }

    // ------------------------------------------
    // ACTUALIZAR ESTADO (Compatibilidad con String)
    // Se usa si el controller recibe estado como string
    // ------------------------------------------
    public Mesa actualizarEstado(Long id, String estado) {
        Mesa mesa = obtenerMesa(id);

        try {
            Mesa.Estado estadoEnum = Mesa.Estado.valueOf(estado.toUpperCase());
            mesa.setEstado(estadoEnum);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Estado inválido. Usa: DISPONIBLE, OCUPADA o RESERVADA");
        }

        return mesaRepository.save(mesa);
    }

    // ------------------------------------------
    // LIBERAR MESA (cuando el mesero no generó pedido)
    // ------------------------------------------
    public Mesa liberarMesa(Long id) {
        Mesa mesa = obtenerMesa(id);
        mesa.setEstado(Mesa.Estado.DISPONIBLE);
        return mesaRepository.save(mesa);
    }

    // ------------------------------------------
    // DESOCUPAR MESA (cuando ya pagó el cliente)
    // ------------------------------------------
    public Mesa desocuparMesa(Long id) {
        Mesa mesa = obtenerMesa(id);
        mesa.setEstado(Mesa.Estado.DISPONIBLE);
        return mesaRepository.save(mesa);
    }

    // ------------------------------------------
    // OCUPAR MESA (cuando se envía pedido desde mesero)
    // ------------------------------------------
    public Mesa ocuparMesa(Long id) {
        Mesa mesa = obtenerMesa(id);
        mesa.setEstado(Mesa.Estado.OCUPADA);
        return mesaRepository.save(mesa);
    }

    // ------------------------------------------
    // RESERVAR MESA (por si lo usas en admin)
    // ------------------------------------------
    public Mesa reservarMesa(Long id) {
        Mesa mesa = obtenerMesa(id);
        mesa.setEstado(Mesa.Estado.RESERVADA);
        return mesaRepository.save(mesa);
    }
}

