package com.cair.prueba.conf;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.cair.prueba.entity.Role;
import com.cair.prueba.entity.Usuario;
import com.cair.prueba.repository.RoleRepository;
import com.cair.prueba.repository.UsuarioRepository;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UsuarioRepository usuarioRepository, RoleRepository rolRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.roleRepository = rolRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        // Crear roles si no existen
        if (roleRepository.count() == 0) {
            Role evaluador = new Role();
            evaluador.setNombre("Evaluador");
            roleRepository.save(evaluador);

            Role promotor = new Role();
            promotor.setNombre("Promotor");
            roleRepository.save(promotor);
        }

        // Crear primer usuario si no existe
        if (usuarioRepository.count() == 0) {
            Usuario admin = new Usuario();
            admin.setNombre("Admin");
            admin.setUsuario("admin");
            admin.setPassword(passwordEncoder.encode("123"));
            admin.setRol(roleRepository.findByNombre("Evaluador"));
            usuarioRepository.save(admin);
        }
    }
}
