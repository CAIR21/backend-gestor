package com.cair.prueba.controller;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.UrlResource;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.cair.prueba.entity.Documento;
import com.cair.prueba.entity.Prospecto;
import com.cair.prueba.service.DocumentoService;
import com.cair.prueba.service.ProspectoService;

import org.springframework.core.io.Resource;

@RestController
@RequestMapping("/api/v1/prospectos")
public class ProspectosController {

    @Autowired
    private ProspectoService prospectoService;

    @Autowired
    private DocumentoService documentoService;

    private static final Set<String> ALLOWED_STATUSES = Set.of("Enviado", "Autorizado", "Rechazado");

    // Crear prospecto con archivos
    @PostMapping(value = "/crear", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Map<String, Object>> createProspectoMultipart(
            @RequestParam String nombre,
            @RequestParam String primerApellido,
            @RequestParam(required = false) String segundoApellido,
            @RequestParam String telefono,
            @RequestParam Long idUsuario,
            @RequestParam(required = false) String estatus,
            @RequestParam(required = false) String observaciones,
            @RequestParam(required = false) List<MultipartFile> documentos) {

        Map<String, Object> body = new HashMap<>();

        try {
               // Validar estatus
            if (estatus != null && !ALLOWED_STATUSES.contains(estatus)) {
                body.put("mensaje", "Estatus inválido");
                body.put("detalle", "Valores permitidos: " + ALLOWED_STATUSES);
                return ResponseEntity.badRequest().body(body);
            }

            // Crear y guardar prospecto
            Prospecto prospecto = new Prospecto();
            prospecto.setNombre(nombre);
            prospecto.setPrimerApellido(primerApellido);
            prospecto.setSegundoApellido(segundoApellido);
            prospecto.setTelefono(telefono);
            prospecto.setIdUsuario(idUsuario);
            prospecto.setEstatus(estatus != null ? estatus : "Enviado");
            prospecto.setObservaciones(observaciones);

            Prospecto saved = prospectoService.createProspecto(prospecto);

            // Guardar documentos si hay
            if (documentos != null && !documentos.isEmpty()) {
                String baseDir = System.getProperty("user.dir") + File.separator + "uploads" + File.separator + saved.getId();
                Path uploadPath = Paths.get(baseDir);
                Files.createDirectories(uploadPath);

                for (MultipartFile file : documentos) {
                    if (!file.isEmpty()) {
                        Path filePath = uploadPath.resolve(file.getOriginalFilename());
                        file.transferTo(filePath.toFile());

                        Documento doc = new Documento();
                        doc.setNombreDocumento(file.getOriginalFilename());
                        doc.setRutaArchivo(filePath.toString());
                        doc.setIdProspecto(saved.getId());
                        documentoService.createDocumento(doc);
                    }
                }
            }

            body.put("mensaje", "Prospecto creado correctamente");
            body.put("prospecto", saved);
            return ResponseEntity.status(HttpStatus.CREATED).body(body);

        } catch (DataIntegrityViolationException ex) {
            body.put("mensaje", "Error de datos");
            body.put("detalle", ex.getMostSpecificCause() != null ? ex.getMostSpecificCause().getMessage()
                    : ex.getMessage());
            return ResponseEntity.badRequest().body(body);
        } catch (IOException ex) {
            body.put("mensaje", "Error al guardar archivos");
            body.put("detalle", ex.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
        } catch (Exception e) {
            body.put("mensaje", "Error interno del servidor");
            body.put("detalle", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
        }
    }

    // Listar prospectos
    @GetMapping
    public ResponseEntity<List<Prospecto>> getAllProspectos(@RequestParam(required = false) Long promotorId) {
        List<Prospecto> lista;

        if (promotorId != null) {
            lista = prospectoService.getProspectosPorPromotor(promotorId);
        } else {
            lista = prospectoService.getAllProspectos();
        }

        // Forzar carga de documentos
        lista.forEach(p -> p.getDocumentos().size());

        return ResponseEntity.ok(lista);
    }
    //Obetener prospecto por id
    @GetMapping("/{id}")
    public ResponseEntity<?> getProspectoById(@PathVariable Long id) {
        Prospecto prospecto = prospectoService.getProspectoById(id);

        if (prospecto == null) {
            Map<String, Object> body = new HashMap<>();
            body.put("mensaje", "No se encontró el prospecto con id " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
        }

        // Forzar carga de documentos
        prospecto.getDocumentos().size();

        return ResponseEntity.ok(prospecto);
    }
    //Descargar los documentos de un prospecto
    @GetMapping("/{prospectoId}/documentos/{filename:.+}/download")
    public ResponseEntity<Resource> descargarDocumento(
            @PathVariable Long prospectoId,
            @PathVariable String filename) throws MalformedURLException {

        Path file = Paths.get(System.getProperty("user.dir"), "uploads", prospectoId.toString(), filename);
        if (!Files.exists(file)) {
            return ResponseEntity.notFound().build();
        }

        UrlResource resource = new UrlResource(file.toUri());
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"")
                .body(resource);
    }
    // Actualizar estatus y observaciones de un prospecto
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateProspecto(
            @PathVariable Long id,
            @RequestBody Prospecto prospecto
    ) {
        Map<String, Object> body = new HashMap<>();
        Prospecto existing = prospectoService.getProspectoById(id);

        if (existing == null) {
            body.put("mensaje", "No se encontró el prospecto");
            body.put("detalle", "No existe un prospecto con id " + id);
            return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
        }

        // Validar estatus
        if (prospecto.getEstatus() != null && !ALLOWED_STATUSES.contains(prospecto.getEstatus())) {
            body.put("mensaje", "Estatus inválido");
            body.put("detalle", "Valores permitidos: " + ALLOWED_STATUSES);
            return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
        }

        // Solo se actualiza el estatus y observaciones
        existing.setEstatus(prospecto.getEstatus() != null ? prospecto.getEstatus() : existing.getEstatus());
        existing.setObservaciones(prospecto.getObservaciones());

        try {
            Prospecto updated = prospectoService.updateProspecto(id, existing);
            body.put("mensaje", "Prospecto actualizado correctamente");
            body.put("detalle", "Se actualizó estatus y observaciones para el prospecto con id " + id);
            body.put("prospecto", updated);
            return new ResponseEntity<>(body, HttpStatus.OK);
        } catch (Exception e) {
            body.put("mensaje", "Error interno del servidor");
            body.put("detalle", e.getMessage());
            return new ResponseEntity<>(body, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
