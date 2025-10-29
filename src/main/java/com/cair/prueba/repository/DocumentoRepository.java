package com.cair.prueba.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.cair.prueba.entity.Documento;
import java.util.List;

@Repository
public interface DocumentoRepository extends JpaRepository<Documento, Long> {
    // Encontrar documentos por idProspecto
    List<Documento> findByIdProspecto(Long idProspecto);
}
