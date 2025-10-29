package com.cair.prueba.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.cair.prueba.entity.Usuario;
import com.cair.prueba.repository.UsuarioRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
public class AuthController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<Map<String,Object>> login(@RequestBody Map<String,String> loginData){
        String usuarioInput = loginData.get("usuario");
        String passwordInput = loginData.get("password");
        // Buscar usuario en la base de datos por nombre de usuario
        Usuario usuario = usuarioRepository.findByUsuario(usuarioInput);

        Map<String,Object> body = new HashMap<>();
        
        // Validacion de usuario y contraseña
        if(usuario == null || !passwordEncoder.matches(passwordInput, usuario.getPassword())){
            body.put("mensaje","Usuario o contraseña incorrectos");
            return ResponseEntity.status(401).body(body);
        }

        //Validacion exitosa
        body.put("mensaje","Login exitoso");
        body.put("usuario", usuario);
        return ResponseEntity.ok(body);
    }
}
