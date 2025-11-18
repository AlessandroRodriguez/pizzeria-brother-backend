package com.pizzeria.backend.controller;

import com.pizzeria.backend.dto.LoginResponse;
import com.pizzeria.backend.model.Usuario;
import com.pizzeria.backend.service.UsuarioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin("*")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // LISTAR USUARIOS
    @GetMapping
    public List<Usuario> listar() {
        return usuarioService.listar();
    }

    // LOGIN SEGURO PARA FRONTEND
    @PostMapping("/login")
    public LoginResponse login(@RequestBody Usuario u) {
        Usuario encontrado = usuarioService.login(u.getUsuario(), u.getClave());

        if (encontrado == null) {
            return new LoginResponse(false, "Usuario o clave incorrectos", null);
        }

        // Crear objeto limpio (NO se envía la clave al frontend)
        Usuario datos = new Usuario();
        datos.setId(encontrado.getId());
        datos.setNombre(encontrado.getNombre());
        datos.setUsuario(encontrado.getUsuario());
        datos.setRol(encontrado.getRol());

        return new LoginResponse(true, "Login correcto", datos);
    }
}

