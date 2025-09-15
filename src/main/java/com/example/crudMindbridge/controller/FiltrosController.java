package com.example.crudMindbridge.controller;

import com.example.crudMindbridge.dto.*;
import com.example.crudMindbridge.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/filtros")
@CrossOrigin(origins = "*")
public class FiltrosController {
    
    @Autowired
    private CiudadService ciudadService;
    
    @Autowired
    private ModalidadService modalidadService;
    
    @Autowired
    private EspecialidadService especialidadService;
    
    @Autowired
    private OtrasCondicionesService otrasCondicionesService;
    
    // Obtener todos los filtros disponibles
    @GetMapping
    public ResponseEntity<ApiResponse<Map<String, Object>>> getAllFiltros() {
        try {
            Map<String, Object> filtros = new HashMap<>();
            filtros.put("ciudades", ciudadService.getAllCiudades());
            filtros.put("modalidades", modalidadService.getAllModalidades());
            filtros.put("especialidades", especialidadService.getAllEspecialidades());
            filtros.put("condiciones", otrasCondicionesService.getAllCondiciones());
            
            return ResponseEntity.ok(ApiResponse.success("Filtros obtenidos exitosamente", filtros));
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body(ApiResponse.error("Error al obtener filtros: " + e.getMessage()));
        }
    }
    
    // Obtener solo ciudades
    @GetMapping("/ciudades")
    public ResponseEntity<ApiResponse<Object>> getCiudades() {
        try {
            return ResponseEntity.ok(ApiResponse.success("Ciudades obtenidas exitosamente", ciudadService.getAllCiudades()));
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body(ApiResponse.error("Error al obtener ciudades: " + e.getMessage()));
        }
    }
    
    // Obtener solo modalidades
    @GetMapping("/modalidades")
    public ResponseEntity<ApiResponse<Object>> getModalidades() {
        try {
            return ResponseEntity.ok(ApiResponse.success("Modalidades obtenidas exitosamente", modalidadService.getAllModalidades()));
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body(ApiResponse.error("Error al obtener modalidades: " + e.getMessage()));
        }
    }
    
    // Obtener solo especialidades
    @GetMapping("/especialidades")
    public ResponseEntity<ApiResponse<Object>> getEspecialidades() {
        try {
            return ResponseEntity.ok(ApiResponse.success("Especialidades obtenidas exitosamente", especialidadService.getAllEspecialidades()));
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body(ApiResponse.error("Error al obtener especialidades: " + e.getMessage()));
        }
    }
    
    // Obtener solo condiciones
    @GetMapping("/condiciones")
    public ResponseEntity<ApiResponse<Object>> getCondiciones() {
        try {
            return ResponseEntity.ok(ApiResponse.success("Condiciones obtenidas exitosamente", otrasCondicionesService.getAllCondiciones()));
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body(ApiResponse.error("Error al obtener condiciones: " + e.getMessage()));
        }
    }
}
