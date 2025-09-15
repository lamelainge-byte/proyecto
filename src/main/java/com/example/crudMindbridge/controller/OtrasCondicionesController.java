package com.example.crudMindbridge.controller;

import com.example.crudMindbridge.dto.ApiResponse;
import com.example.crudMindbridge.dto.OtrasCondicionesDTO;
import com.example.crudMindbridge.service.OtrasCondicionesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/condiciones")
@CrossOrigin(origins = "*")
public class OtrasCondicionesController {
    
    @Autowired
    private OtrasCondicionesService otrasCondicionesService;
    
    // Obtener todas las condiciones
    @GetMapping
    public ResponseEntity<ApiResponse<List<OtrasCondicionesDTO>>> getAllCondiciones() {
        try {
            List<OtrasCondicionesDTO> condiciones = otrasCondicionesService.getAllCondiciones();
            return ResponseEntity.ok(ApiResponse.success("Condiciones obtenidas exitosamente", condiciones));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Error al obtener condiciones: " + e.getMessage()));
        }
    }
    
    // Obtener condición por ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<OtrasCondicionesDTO>> getCondicionById(@PathVariable Integer id) {
        try {
            Optional<OtrasCondicionesDTO> condicion = otrasCondicionesService.getCondicionById(id);
            if (condicion.isPresent()) {
                return ResponseEntity.ok(ApiResponse.success("Condición encontrada", condicion.get()));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ApiResponse.notFound("Condición no encontrada"));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Error al obtener condición: " + e.getMessage()));
        }
    }
    
    // Crear nueva condición
    @PostMapping
    public ResponseEntity<ApiResponse<OtrasCondicionesDTO>> createCondicion(@RequestBody OtrasCondicionesDTO condicionDTO) {
        try {
            OtrasCondicionesDTO condicion = otrasCondicionesService.createCondicion(condicionDTO);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponse.success("Condición creada exitosamente", condicion));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error("Error al crear condición: " + e.getMessage()));
        }
    }
    
    // Actualizar condición
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<OtrasCondicionesDTO>> updateCondicion(@PathVariable Integer id, 
                                                                              @RequestBody OtrasCondicionesDTO condicionDTO) {
        try {
            Optional<OtrasCondicionesDTO> condicion = otrasCondicionesService.updateCondicion(id, condicionDTO);
            if (condicion.isPresent()) {
                return ResponseEntity.ok(ApiResponse.success("Condición actualizada exitosamente", condicion.get()));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ApiResponse.notFound("Condición no encontrada"));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error("Error al actualizar condición: " + e.getMessage()));
        }
    }
    
    // Eliminar condición
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteCondicion(@PathVariable Integer id) {
        try {
            boolean deleted = otrasCondicionesService.deleteCondicion(id);
            if (deleted) {
                return ResponseEntity.ok(ApiResponse.success("Condición eliminada exitosamente", "Condición eliminada"));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ApiResponse.notFound("Condición no encontrada"));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Error al eliminar condición: " + e.getMessage()));
        }
    }
    
    // Buscar condiciones por nombre
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<OtrasCondicionesDTO>>> searchCondicionesByName(@RequestParam String nombre) {
        try {
            List<OtrasCondicionesDTO> condiciones = otrasCondicionesService.searchCondicionesByName(nombre);
            return ResponseEntity.ok(ApiResponse.success("Búsqueda realizada exitosamente", condiciones));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Error en la búsqueda: " + e.getMessage()));
        }
    }
}
