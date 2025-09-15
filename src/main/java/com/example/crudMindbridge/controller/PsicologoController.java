package com.example.crudMindbridge.controller;

import com.example.crudMindbridge.dto.*;
import com.example.crudMindbridge.service.PsicologoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/psicologos")
@CrossOrigin(origins = "*")
public class PsicologoController {
    
    @Autowired
    private PsicologoService psicologoService;
    
    // Obtener todos los psicólogos
    @GetMapping
    public ResponseEntity<ApiResponse<List<PsicologoDTO>>> getAllPsicologos() {
        try {
            List<PsicologoDTO> psicologos = psicologoService.getAllPsicologos();
            return ResponseEntity.ok(ApiResponse.success("Psicólogos obtenidos exitosamente", psicologos));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Error al obtener psicólogos: " + e.getMessage()));
        }
    }
    
    // Obtener psicólogo por ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PsicologoDTO>> getPsicologoById(@PathVariable Integer id) {
        try {
            Optional<PsicologoDTO> psicologo = psicologoService.getPsicologoById(id);
            if (psicologo.isPresent()) {
                return ResponseEntity.ok(ApiResponse.success("Psicólogo encontrado", psicologo.get()));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ApiResponse.notFound("Psicólogo no encontrado"));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Error al obtener psicólogo: " + e.getMessage()));
        }
    }
    
    // Crear nuevo psicólogo
    @PostMapping
    public ResponseEntity<ApiResponse<PsicologoDTO>> createPsicologo(@RequestBody PsicologoRequestDTO requestDTO) {
        try {
            PsicologoDTO psicologo = psicologoService.createPsicologo(requestDTO);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponse.success("Psicólogo creado exitosamente", psicologo));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error("Error al crear psicólogo: " + e.getMessage()));
        }
    }
    
    // Actualizar psicólogo
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<PsicologoDTO>> updatePsicologo(@PathVariable Integer id, 
                                                                    @RequestBody PsicologoRequestDTO requestDTO) {
        try {
            Optional<PsicologoDTO> psicologo = psicologoService.updatePsicologo(id, requestDTO);
            if (psicologo.isPresent()) {
                return ResponseEntity.ok(ApiResponse.success("Psicólogo actualizado exitosamente", psicologo.get()));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ApiResponse.notFound("Psicólogo no encontrado"));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error("Error al actualizar psicólogo: " + e.getMessage()));
        }
    }
    
    // Eliminar psicólogo
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deletePsicologo(@PathVariable Integer id) {
        try {
            boolean deleted = psicologoService.deletePsicologo(id);
            if (deleted) {
                return ResponseEntity.ok(ApiResponse.success("Psicólogo eliminado exitosamente", "Psicólogo eliminado"));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ApiResponse.notFound("Psicólogo no encontrado"));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Error al eliminar psicólogo: " + e.getMessage()));
        }
    }
    
    // Buscar psicólogos con filtros
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<PsicologoDTO>>> searchPsicologos(
            @RequestParam(required = false) Integer idCiudad,
            @RequestParam(required = false) Integer idModalidad,
            @RequestParam(required = false) Integer idEspecialidad,
            @RequestParam(required = false) BigDecimal costoMin,
            @RequestParam(required = false) BigDecimal costoMax) {
        try {
            List<PsicologoDTO> psicologos = psicologoService.searchPsicologos(
                    idCiudad, idModalidad, idEspecialidad, costoMin, costoMax);
            return ResponseEntity.ok(ApiResponse.success("Búsqueda realizada exitosamente", psicologos));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Error en la búsqueda: " + e.getMessage()));
        }
    }
    
    // Buscar psicólogos por nombre
    @GetMapping("/search/name")
    public ResponseEntity<ApiResponse<List<PsicologoDTO>>> searchPsicologosByName(@RequestParam String nombre) {
        try {
            List<PsicologoDTO> psicologos = psicologoService.searchPsicologosByName(nombre);
            return ResponseEntity.ok(ApiResponse.success("Búsqueda por nombre realizada exitosamente", psicologos));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Error en la búsqueda por nombre: " + e.getMessage()));
        }
    }
    
    // Búsqueda con filtros
    @GetMapping("/search/filters")
    public ResponseEntity<ApiResponse<List<PsicologoDTO>>> searchPsicologosWithFilters(
            @RequestParam(required = false) Integer ciudadId,
            @RequestParam(required = false) Integer modalidadId,
            @RequestParam(required = false) Integer especialidadId,
            @RequestParam(required = false) Integer condicionId) {
        try {
            List<PsicologoDTO> psicologos = psicologoService.searchPsicologosWithFilters(
                    ciudadId, modalidadId, especialidadId, condicionId);
            return ResponseEntity.ok(ApiResponse.success("Búsqueda con filtros realizada exitosamente", psicologos));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Error en la búsqueda con filtros: " + e.getMessage()));
        }
    }
}
