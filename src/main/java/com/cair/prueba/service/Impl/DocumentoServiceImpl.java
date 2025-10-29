package com.cair.prueba.service.Impl;

import com.cair.prueba.entity.Documento;
import com.cair.prueba.entity.Prospecto;
import com.cair.prueba.repository.DocumentoRepository;
import com.cair.prueba.service.DocumentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

@Service
public class DocumentoServiceImpl implements DocumentoService {

    private static final String UPLOAD_DIR = "uploads/";

    @Autowired
    private DocumentoRepository documentoRepository;
    // Crear un nuevo documento 
    @Override
    public Documento createDocumento(Documento documento) {
        return documentoRepository.save(documento);
    }
    // Guardar archivo y crear documento asociado
    @Override
    public Documento saveDocumento(MultipartFile file, String nombreDocumento, Prospecto prospecto) throws Exception {
        File uploadDir = new File(UPLOAD_DIR);
        if (!uploadDir.exists()) uploadDir.mkdirs();

        String originalFileName = file.getOriginalFilename();
        if (originalFileName == null) originalFileName = "archivo_desconocido";

        String fileName = StringUtils.cleanPath(originalFileName);
        String rutaArchivo = UPLOAD_DIR + System.currentTimeMillis() + "_" + fileName;

        try (FileOutputStream fos = new FileOutputStream(rutaArchivo)) {
            fos.write(file.getBytes());
        } catch (IOException e) {
            throw new Exception("Error guardando archivo: " + e.getMessage());
        }

        Documento documento = new Documento();
        documento.setNombreDocumento(nombreDocumento);
        documento.setRutaArchivo(rutaArchivo);
        documento.setIdProspecto(prospecto.getId());

        return documentoRepository.save(documento);
    }
    // Obtener documentos por prospecto
    @Override
    public List<Documento> getDocumentosByProspecto(Prospecto prospecto) {
        return documentoRepository.findByIdProspecto(prospecto.getId());
    }
}
