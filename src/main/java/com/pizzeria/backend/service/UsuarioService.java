package com.pizzeria.backend.service;

import com.pizzeria.backend.model.Usuario;
import com.pizzeria.backend.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    // LISTAR
    public List<Usuario> listar() {
        return usuarioRepository.findAll();
    }

    // LOGIN
    public Usuario login(String usuario, String clave) {
        return usuarioRepository.findByUsuarioAndClave(usuario, clave);
    }
}
