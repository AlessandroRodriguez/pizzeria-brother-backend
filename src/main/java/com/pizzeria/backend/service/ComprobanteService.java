package com.pizzeria.backend.service;

import com.pizzeria.backend.model.Comprobante;
import com.pizzeria.backend.repository.ComprobanteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ComprobanteService {

    @Autowired
    private ComprobanteRepository comprobanteRepository;

    public List<Comprobante> listar() {
        return comprobanteRepository.findAll();
    }

    public Comprobante registrar(Comprobante comprobante) {
        return comprobanteRepository.save(comprobante);
    }
}
