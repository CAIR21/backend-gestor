package com.cair.prueba.service;

import java.util.List;
import com.cair.prueba.entity.Usuario;

public interface UsuarioService {
    // Obtener todos los usuarios
    List<Usuario> getAllUsuarios();
    // Obtener un usuario por su ID
    Usuario getUsuarioById(Long id);
    // Crear un nuevo usuario
    Usuario createUsuario(Usuario usuario);
    // Actualizar un usuario
    Usuario updateUsuario(Long id, Usuario usuario);
    // Eliminar un usuario
    void deleteUsuario(Long id);
}
