package com.cair.prueba.service;

import com.cair.prueba.entity.Prospecto;
import java.util.List;

public interface ProspectoService {
    // Crear un nuevo prospecto
    Prospecto createProspecto(Prospecto prospecto);
    // Obtener un prospecto por su ID
    Prospecto getProspectoById(Long id);
    // Actualizar un prospecto
    Prospecto updateProspecto(Long id, Prospecto prospecto);
    // Obtener todos los prospectos
    List<Prospecto> getAllProspectos();
    // Obtener prospectos por promotor
    List<Prospecto> getProspectosPorPromotor(Long idUsuario);
}
