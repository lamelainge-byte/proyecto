package com.example.crudMindbridge.controller;

import com.example.crudMindbridge.dto.ApiResponse;
import com.example.crudMindbridge.dto.EspecialidadDTO;
import com.example.crudMindbridge.service.EspecialidadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/especialidades")
@CrossOrigin(origins = "*")
public class EspecialidadController {
    
    @Autowired
    private EspecialidadService especialidadService;
    
    // Obtener todas las especialidades
    @GetMapping
    public ResponseEntity<ApiResponse<List<EspecialidadDTO>>> getAllEspecialidades() {
        try {
            List<EspecialidadDTO> especialidades = especialidadService.getAllEspecialidades();
            return ResponseEntity.ok(ApiResponse.success("Especialidades obtenidas exitosamente", especialidades));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Error al obtener especialidades: " + e.getMessage()));
        }
    }
    
    // Obtener especialidad por ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<EspecialidadDTO>> getEspecialidadById(@PathVariable Integer id) {
        try {
            Optional<EspecialidadDTO> especialidad = especialidadService.getEspecialidadById(id);
            if (especialidad.isPresent()) {
                return ResponseEntity.ok(ApiResponse.success("Especialidad encontrada", especialidad.get()));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ApiResponse.notFound("Especialidad no encontrada"));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Error al obtener especialidad: " + e.getMessage()));
        }
    }
    
    // Crear nueva especialidad
    @PostMapping
    public ResponseEntity<ApiResponse<EspecialidadDTO>> createEspecialidad(@RequestBody EspecialidadDTO especialidadDTO) {
        try {
            EspecialidadDTO especialidad = especialidadService.createEspecialidad(especialidadDTO);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponse.success("Especialidad creada exitosamente", especialidad));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error("Error al crear especialidad: " + e.getMessage()));
        }
    }
    
    // Actualizar especialidad
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<EspecialidadDTO>> updateEspecialidad(@PathVariable Integer id, 
                                                                             @RequestBody EspecialidadDTO especialidadDTO) {
        try {
            Optional<EspecialidadDTO> especialidad = especialidadService.updateEspecialidad(id, especialidadDTO);
            if (especialidad.isPresent()) {
                return ResponseEntity.ok(ApiResponse.success("Especialidad actualizada exitosamente", especialidad.get()));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ApiResponse.notFound("Especialidad no encontrada"));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error("Error al actualizar especialidad: " + e.getMessage()));
        }
    }
    
    // Eliminar especialidad
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteEspecialidad(@PathVariable Integer id) {
        try {
            boolean deleted = especialidadService.deleteEspecialidad(id);
            if (deleted) {
                return ResponseEntity.ok(ApiResponse.success("Especialidad eliminada exitosamente", "Especialidad eliminada"));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ApiResponse.notFound("Especialidad no encontrada"));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Error al eliminar especialidad: " + e.getMessage()));
        }
    }
    
    // Buscar especialidades por nombre
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<EspecialidadDTO>>> searchEspecialidadesByName(@RequestParam String nombre) {
        try {
            List<EspecialidadDTO> especialidades = especialidadService.searchEspecialidadesByName(nombre);
            return ResponseEntity.ok(ApiResponse.success("Búsqueda realizada exitosamente", especialidades));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Error en la búsqueda: " + e.getMessage()));
        }
    }
}
