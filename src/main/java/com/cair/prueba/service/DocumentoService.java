package com.cair.prueba.service;

import java.util.List;
import org.springframework.web.multipart.MultipartFile;
import com.cair.prueba.entity.Documento;
import com.cair.prueba.entity.Prospecto;

public interface DocumentoService {
    // Crear un nuevo documento
    Documento createDocumento(Documento documento);
    // Guardar archivo y crear documento asociado
    Documento saveDocumento(MultipartFile file, String nombreDocumento, Prospecto prospecto) throws Exception;
    // Obtener documentos por prospecto
    List<Documento> getDocumentosByProspecto(Prospecto prospecto);
}
