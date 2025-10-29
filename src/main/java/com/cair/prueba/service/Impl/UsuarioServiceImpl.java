package com.cair.prueba.service.Impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import com.cair.prueba.entity.Usuario;
import com.cair.prueba.repository.UsuarioRepository;
import com.cair.prueba.service.UsuarioService;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;
    // Codificador de contraseña
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;
    // Obtener todos los usuarios
    @Override
    public List<Usuario> getAllUsuarios() {
        return usuarioRepository.findAll();
    }
    // Obtener un usuario por su ID
    @Override
    public Usuario getUsuarioById(Long id) {
        return usuarioRepository.findById(id).orElse(null);
    }
    // Crear un nuevo usuario
    @Override
    public Usuario createUsuario(Usuario usuario) {
        // Hashear la contraseña antes de guardar
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        return usuarioRepository.save(usuario);
    }
    // Actualizar un usuario
    @Override
    public Usuario updateUsuario(Long id, Usuario usuario) {
        return usuarioRepository.findById(id).map(existing -> {
            if (usuario.getNombre() != null) existing.setNombre(usuario.getNombre());
            if (usuario.getUsuario() != null) existing.setUsuario(usuario.getUsuario());
            if (usuario.getPassword() != null) existing.setPassword(passwordEncoder.encode(usuario.getPassword()));
            if (usuario.getRol() != null) existing.setRol(usuario.getRol());
            return usuarioRepository.save(existing);
        }).orElse(null);
    }
    // Eliminar un usuario 
    @Override
    public void deleteUsuario(Long id) {
        usuarioRepository.deleteById(id);
    }
}
