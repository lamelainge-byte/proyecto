package com.example.crudMindbridge.controller;

import com.example.crudMindbridge.dto.ApiResponse;
import com.example.crudMindbridge.dto.ServicioDTO;
import com.example.crudMindbridge.service.ServicioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/servicios")
@CrossOrigin(origins = "*")
public class ServicioController {
    
    @Autowired
    private ServicioService servicioService;
    
    // Obtener todos los servicios
    @GetMapping
    public ResponseEntity<ApiResponse<List<ServicioDTO>>> getAllServicios() {
        try {
            List<ServicioDTO> servicios = servicioService.getAllServicios();
            return ResponseEntity.ok(ApiResponse.success("Servicios obtenidos exitosamente", servicios));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Error al obtener servicios: " + e.getMessage()));
        }
    }
    
    // Obtener servicio por ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ServicioDTO>> getServicioById(@PathVariable Integer id) {
        try {
            Optional<ServicioDTO> servicio = servicioService.getServicioById(id);
            if (servicio.isPresent()) {
                return ResponseEntity.ok(ApiResponse.success("Servicio encontrado", servicio.get()));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ApiResponse.notFound("Servicio no encontrado"));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Error al obtener servicio: " + e.getMessage()));
        }
    }
    
    // Buscar servicios con filtros
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<ServicioDTO>>> searchServicios(
            @RequestParam(required = false) Integer idCiudad,
            @RequestParam(required = false) Integer idModalidad,
            @RequestParam(required = false) Double costoMin,
            @RequestParam(required = false) Double costoMax) {
        try {
            List<ServicioDTO> servicios = servicioService.searchServicios(idCiudad, idModalidad, costoMin, costoMax);
            return ResponseEntity.ok(ApiResponse.success("Búsqueda realizada exitosamente", servicios));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Error en la búsqueda: " + e.getMessage()));
        }
    }
    
    // Buscar servicios por nombre
    @GetMapping("/search/name")
    public ResponseEntity<ApiResponse<List<ServicioDTO>>> searchServiciosByName(@RequestParam String nombre) {
        try {
            List<ServicioDTO> servicios = servicioService.searchServiciosByName(nombre);
            return ResponseEntity.ok(ApiResponse.success("Búsqueda por nombre realizada exitosamente", servicios));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Error en la búsqueda por nombre: " + e.getMessage()));
        }
    }
    
    // Obtener servicios gratuitos
    @GetMapping("/gratuitos")
    public ResponseEntity<ApiResponse<List<ServicioDTO>>> getServiciosGratuitos() {
        try {
            List<ServicioDTO> servicios = servicioService.getServiciosGratuitos();
            return ResponseEntity.ok(ApiResponse.success("Servicios gratuitos obtenidos exitosamente", servicios));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Error al obtener servicios gratuitos: " + e.getMessage()));
        }
    }
    
    // Obtener servicios por ciudad
    @GetMapping("/ciudad/{idCiudad}")
    public ResponseEntity<ApiResponse<List<ServicioDTO>>> getServiciosByCiudad(@PathVariable Integer idCiudad) {
        try {
            List<ServicioDTO> servicios = servicioService.getServiciosByCiudad(idCiudad);
            return ResponseEntity.ok(ApiResponse.success("Servicios por ciudad obtenidos exitosamente", servicios));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Error al obtener servicios por ciudad: " + e.getMessage()));
        }
    }
    
    // Obtener servicios por modalidad
    @GetMapping("/modalidad/{idModalidad}")
    public ResponseEntity<ApiResponse<List<ServicioDTO>>> getServiciosByModalidad(@PathVariable Integer idModalidad) {
        try {
            List<ServicioDTO> servicios = servicioService.getServiciosByModalidad(idModalidad);
            return ResponseEntity.ok(ApiResponse.success("Servicios por modalidad obtenidos exitosamente", servicios));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Error al obtener servicios por modalidad: " + e.getMessage()));
        }
    }
}