package com.pizzeria.backend.repository;

import com.pizzeria.backend.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Usuario findByUsuarioAndClave(String usuario, String clave);

}
