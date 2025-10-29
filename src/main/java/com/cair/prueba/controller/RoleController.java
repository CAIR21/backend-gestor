package com.cair.prueba.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.cair.prueba.entity.Role;
import com.cair.prueba.repository.RoleRepository;

@RestController
@RequestMapping("/api/v1/roles")
public class RoleController {

    @Autowired
    private RoleRepository roleRepository;
    // Obtener todos los roles
    @GetMapping
    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }
    // Obtener rol por ID
    @GetMapping("/{id}")
    public Role getRoleById(@PathVariable Long id) {
        return roleRepository.findById(id).orElse(null);
    }
    // Crear nuevo rol
    @PostMapping
    public Role createRole(@RequestBody Role role) {
        return roleRepository.save(role);
    }
    // Actualizar rol existente
    @PutMapping("/{id}")
    public Role updateRole(@PathVariable Long id, @RequestBody Role role) {
        return roleRepository.findById(id).map(existing -> {
            if(role.getNombre() != null) existing.setNombre(role.getNombre());
            return roleRepository.save(existing);
        }).orElse(null);
    }
    // Eliminar rol
    @DeleteMapping("/{id}")
    public void deleteRole(@PathVariable Long id) {
        roleRepository.deleteById(id);
    }
}
