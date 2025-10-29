package com.cair.prueba.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.cair.prueba.entity.Usuario;
import com.cair.prueba.service.UsuarioService;

@RestController
@RequestMapping("/api/v1/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    // Obtener todos los usuarios
    @GetMapping
    public List<Usuario> getAllUsuarios() {
        return usuarioService.getAllUsuarios();
    }
    // Obtener usuario por ID
    @GetMapping("/{id}")
    public Usuario getUsuarioById(@PathVariable Long id) {
        return usuarioService.getUsuarioById(id);
    }
    // Crear nuevo usuario
    @PostMapping
    public ResponseEntity<Map<String,Object>> createUsuario(@RequestBody Usuario usuario) {
        Usuario saved = usuarioService.createUsuario(usuario);
        Map<String,Object> body = new HashMap<>();
        body.put("mensaje","Usuario creado correctamente");
        body.put("usuario", saved);
        return new ResponseEntity<>(body, HttpStatus.CREATED);
    }
    // Actualizar usuario existente
    @PutMapping("/{id}")
    public ResponseEntity<Map<String,Object>> updateUsuario(@PathVariable Long id, @RequestBody Usuario usuario) {
        Usuario updated = usuarioService.updateUsuario(id, usuario);
        Map<String,Object> body = new HashMap<>();
        if(updated == null) {
            body.put("mensaje","Usuario no encontrado");
            return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
        }
        body.put("mensaje","Usuario actualizado correctamente");
        body.put("usuario", updated);
        return ResponseEntity.ok(body);
    }
    // Eliminar usuario
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String,Object>> deleteUsuario(@PathVariable Long id) {
        usuarioService.deleteUsuario(id);
        Map<String,Object> body = new HashMap<>();
        body.put("mensaje","Usuario eliminado correctamente");
        return ResponseEntity.ok(body);
    }
}
