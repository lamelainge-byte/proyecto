package com.example.crudMindbridge.controller;

import com.example.crudMindbridge.dto.ApiResponse;
import com.example.crudMindbridge.dto.CiudadDTO;
import com.example.crudMindbridge.service.CiudadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/ciudades")
@CrossOrigin(origins = "*")
public class CiudadController {
    
    @Autowired
    private CiudadService ciudadService;
    
    // Obtener todas las ciudades
    @GetMapping
    public ResponseEntity<ApiResponse<List<CiudadDTO>>> getAllCiudades() {
        try {
            List<CiudadDTO> ciudades = ciudadService.getAllCiudades();
            return ResponseEntity.ok(ApiResponse.success("Ciudades obtenidas exitosamente", ciudades));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Error al obtener ciudades: " + e.getMessage()));
        }
    }
    
    // Obtener ciudad por ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CiudadDTO>> getCiudadById(@PathVariable Integer id) {
        try {
            Optional<CiudadDTO> ciudad = ciudadService.getCiudadById(id);
            if (ciudad.isPresent()) {
                return ResponseEntity.ok(ApiResponse.success("Ciudad encontrada", ciudad.get()));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ApiResponse.notFound("Ciudad no encontrada"));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Error al obtener ciudad: " + e.getMessage()));
        }
    }
    
    // Crear nueva ciudad
    @PostMapping
    public ResponseEntity<ApiResponse<CiudadDTO>> createCiudad(@RequestBody CiudadDTO ciudadDTO) {
        try {
            CiudadDTO ciudad = ciudadService.createCiudad(ciudadDTO);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponse.success("Ciudad creada exitosamente", ciudad));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error("Error al crear ciudad: " + e.getMessage()));
        }
    }
    
    // Actualizar ciudad
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CiudadDTO>> updateCiudad(@PathVariable Integer id, 
                                                              @RequestBody CiudadDTO ciudadDTO) {
        try {
            Optional<CiudadDTO> ciudad = ciudadService.updateCiudad(id, ciudadDTO);
            if (ciudad.isPresent()) {
                return ResponseEntity.ok(ApiResponse.success("Ciudad actualizada exitosamente", ciudad.get()));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ApiResponse.notFound("Ciudad no encontrada"));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error("Error al actualizar ciudad: " + e.getMessage()));
        }
    }
    
    // Eliminar ciudad
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteCiudad(@PathVariable Integer id) {
        try {
            boolean deleted = ciudadService.deleteCiudad(id);
            if (deleted) {
                return ResponseEntity.ok(ApiResponse.success("Ciudad eliminada exitosamente", "Ciudad eliminada"));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ApiResponse.notFound("Ciudad no encontrada"));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Error al eliminar ciudad: " + e.getMessage()));
        }
    }
    
    // Buscar ciudades por nombre
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<CiudadDTO>>> searchCiudadesByName(@RequestParam String nombre) {
        try {
            List<CiudadDTO> ciudades = ciudadService.searchCiudadesByName(nombre);
            return ResponseEntity.ok(ApiResponse.success("Búsqueda realizada exitosamente", ciudades));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Error en la búsqueda: " + e.getMessage()));
        }
    }
}