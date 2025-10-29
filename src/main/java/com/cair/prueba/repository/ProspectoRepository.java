package com.cair.prueba.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.cair.prueba.entity.Prospecto;
import java.util.List;

@Repository
public interface ProspectoRepository extends JpaRepository<Prospecto, Long> {
    // Filtrar prospectos por idUsuario
    List<Prospecto> findByIdUsuario(Long idUsuario);
}
