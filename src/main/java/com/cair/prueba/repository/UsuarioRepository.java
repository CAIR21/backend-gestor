package com.cair.prueba.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.cair.prueba.entity.Usuario;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // Encontrar un usuario por su nombre de usuario
    Usuario findByUsuario(String usuario);
}
