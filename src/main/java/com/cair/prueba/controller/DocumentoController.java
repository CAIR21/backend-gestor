package com.cair.prueba.controller;

import com.cair.prueba.entity.Documento;
import com.cair.prueba.entity.Prospecto;
import com.cair.prueba.service.DocumentoService;
import com.cair.prueba.service.ProspectoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/prospectos/{prospectoId}/documentos")
public class DocumentoController {

    @Autowired
    private DocumentoService documentoService;

    @Autowired
    private ProspectoService prospectoService;

    @PostMapping
    public ResponseEntity<Map<String, Object>> uploadDocumento(
            @PathVariable Long prospectoId,
            @RequestParam MultipartFile file,
            @RequestParam String nombreDocumento) {

        Map<String, Object> response = new HashMap<>();
        try {
             // Buscar prospecto por ID
            Prospecto prospecto = prospectoService.getProspectoById(prospectoId);
            if (prospecto == null) {
                response.put("mensaje", "Prospecto no encontrado");
                return ResponseEntity.badRequest().body(response);
            }
            // Guardar documento
            Documento doc = documentoService.saveDocumento(file, nombreDocumento, prospecto);
            response.put("mensaje", "Documento subido correctamente");
            response.put("documento", doc);
            return ResponseEntity.ok(response);
            // Manejo de errores
        } catch (Exception e) {
            response.put("mensaje", "Error al subir documento");
            response.put("detalle", e.getMessage());
            return ResponseEntity.internalServerError().body(response);
        }
    }

    // Obtener todos los documentos de un prospecto
    @GetMapping
    public ResponseEntity<List<Documento>> getDocumentos(@PathVariable Long prospectoId) {
        // Buscar prospecto por ID
        Prospecto prospecto = prospectoService.getProspectoById(prospectoId);
        if (prospecto == null) {
            return ResponseEntity.badRequest().build();
        }
        // Obtener documentos asociados
        List<Documento> documentos = documentoService.getDocumentosByProspecto(prospecto);
        return ResponseEntity.ok(documentos);
    }
}
