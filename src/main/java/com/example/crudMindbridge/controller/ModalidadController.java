package com.example.crudMindbridge.controller;

import com.example.crudMindbridge.dto.ApiResponse;
import com.example.crudMindbridge.dto.ModalidadDTO;
import com.example.crudMindbridge.service.ModalidadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/modalidades")
@CrossOrigin(origins = "*")
public class ModalidadController {
    
    @Autowired
    private ModalidadService modalidadService;
    
    // Obtener todas las modalidades
    @GetMapping
    public ResponseEntity<ApiResponse<List<ModalidadDTO>>> getAllModalidades() {
        try {
            List<ModalidadDTO> modalidades = modalidadService.getAllModalidades();
            return ResponseEntity.ok(ApiResponse.success("Modalidades obtenidas exitosamente", modalidades));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Error al obtener modalidades: " + e.getMessage()));
        }
    }
    
    // Obtener modalidad por ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ModalidadDTO>> getModalidadById(@PathVariable Integer id) {
        try {
            Optional<ModalidadDTO> modalidad = modalidadService.getModalidadById(id);
            if (modalidad.isPresent()) {
                return ResponseEntity.ok(ApiResponse.success("Modalidad encontrada", modalidad.get()));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ApiResponse.notFound("Modalidad no encontrada"));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Error al obtener modalidad: " + e.getMessage()));
        }
    }
    
    // Crear nueva modalidad
    @PostMapping
    public ResponseEntity<ApiResponse<ModalidadDTO>> createModalidad(@RequestBody ModalidadDTO modalidadDTO) {
        try {
            ModalidadDTO modalidad = modalidadService.createModalidad(modalidadDTO);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponse.success("Modalidad creada exitosamente", modalidad));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error("Error al crear modalidad: " + e.getMessage()));
        }
    }
    
    // Actualizar modalidad
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ModalidadDTO>> updateModalidad(@PathVariable Integer id, 
                                                                     @RequestBody ModalidadDTO modalidadDTO) {
        try {
            Optional<ModalidadDTO> modalidad = modalidadService.updateModalidad(id, modalidadDTO);
            if (modalidad.isPresent()) {
                return ResponseEntity.ok(ApiResponse.success("Modalidad actualizada exitosamente", modalidad.get()));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ApiResponse.notFound("Modalidad no encontrada"));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error("Error al actualizar modalidad: " + e.getMessage()));
        }
    }
    
    // Eliminar modalidad
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteModalidad(@PathVariable Integer id) {
        try {
            boolean deleted = modalidadService.deleteModalidad(id);
            if (deleted) {
                return ResponseEntity.ok(ApiResponse.success("Modalidad eliminada exitosamente", "Modalidad eliminada"));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ApiResponse.notFound("Modalidad no encontrada"));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Error al eliminar modalidad: " + e.getMessage()));
        }
    }
    
    // Buscar modalidades por nombre
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<ModalidadDTO>>> searchModalidadesByName(@RequestParam String nombre) {
        try {
            List<ModalidadDTO> modalidades = modalidadService.searchModalidadesByName(nombre);
            return ResponseEntity.ok(ApiResponse.success("Búsqueda realizada exitosamente", modalidades));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Error en la búsqueda: " + e.getMessage()));
        }
    }
}