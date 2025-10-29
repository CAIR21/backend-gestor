package com.cair.prueba.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.cair.prueba.entity.Role;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
    // Encontrar un rol por su nombre
    Role findByNombre(String nombre);
}
