package com.cair.prueba.service.Impl;

import com.cair.prueba.entity.Prospecto;
import com.cair.prueba.repository.ProspectoRepository;
import com.cair.prueba.service.ProspectoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProspectoServiceImpl implements ProspectoService {

    @Autowired
    private ProspectoRepository prospectoRepository;
    // Crear un nuevo prospecto
    @Override
    public Prospecto createProspecto(Prospecto prospecto) {
        return prospectoRepository.save(prospecto);
    }
    // Obtener un prospecto por su ID
    @Override
    public Prospecto getProspectoById(Long id) {
        return prospectoRepository.findById(id).orElse(null);
    }
    // Obtener todos los prospectos
    @Override
    public List<Prospecto> getAllProspectos() {
        return prospectoRepository.findAll();
    }

    // Actualizar un prospecto
    @Override
    public Prospecto updateProspecto(Long id, Prospecto prospecto) {
        Prospecto existing = prospectoRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setNombre(prospecto.getNombre());
            existing.setPrimerApellido(prospecto.getPrimerApellido());
            existing.setSegundoApellido(prospecto.getSegundoApellido());
            existing.setTelefono(prospecto.getTelefono());
            existing.setEstatus(prospecto.getEstatus());
            existing.setObservaciones(prospecto.getObservaciones());
            return prospectoRepository.save(existing);
        }
        return null;
    }
    // Obtener prospectos por promotor
    @Override
    public List<Prospecto> getProspectosPorPromotor(Long idUsuario) {
        return prospectoRepository.findByIdUsuario(idUsuario);
    }
}
