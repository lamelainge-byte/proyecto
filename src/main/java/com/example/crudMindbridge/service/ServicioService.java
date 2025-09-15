package com.example.crudMindbridge.service;

import com.example.crudMindbridge.dto.ServicioDTO;
import com.example.crudMindbridge.entities.Servicio;
import com.example.crudMindbridge.repository.ServicioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class ServicioService {
    
    @Autowired
    private ServicioRepository servicioRepository;
    
    // Obtener todos los servicios
    public List<ServicioDTO> getAllServicios() {
        return servicioRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    // Obtener servicio por ID
    public Optional<ServicioDTO> getServicioById(Integer id) {
        return servicioRepository.findById(id)
                .map(this::convertToDTO);
    }
    
    // Buscar servicios con filtros
    public List<ServicioDTO> searchServicios(Integer idCiudad, Integer idModalidad, 
                                            Double costoMin, Double costoMax) {
        return servicioRepository.findWithFilters(idCiudad, idModalidad, costoMin, costoMax)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    // Buscar servicios por nombre
    public List<ServicioDTO> searchServiciosByName(String nombre) {
        return servicioRepository.findByNombreServicioContainingIgnoreCase(nombre)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    // Buscar servicios gratuitos
    public List<ServicioDTO> getServiciosGratuitos() {
        return servicioRepository.findServiciosGratuitos().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    // Buscar servicios por ciudad
    public List<ServicioDTO> getServiciosByCiudad(Integer idCiudad) {
        return servicioRepository.findByCiudadIdCiudad(idCiudad).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    // Buscar servicios por modalidad
    public List<ServicioDTO> getServiciosByModalidad(Integer idModalidad) {
        return servicioRepository.findByModalidadIdModalidad(idModalidad).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    // Convertir entidad a DTO
    private ServicioDTO convertToDTO(Servicio servicio) {
        ServicioDTO dto = new ServicioDTO();
        dto.setIdServicio(servicio.getIdServicio());
        dto.setNombreServicio(servicio.getNombreServicio());
        dto.setImagenServicio(servicio.getImagenServicio());
        dto.setOrigenServicio(servicio.getOrigenServicio());
        dto.setDetallesServicio(servicio.getDetallesServicio());
        dto.setNumeroServicio(servicio.getNumeroServicio());
        dto.setCorreoServicio(servicio.getCorreoServicio());
        dto.setDireccionServicio(servicio.getDireccionServicio());
        dto.setCostoServicio(servicio.getCostoServicio());
        
        // Convertir relaciones
        if (servicio.getCiudad() != null) {
            dto.setCiudad(new com.example.crudMindbridge.dto.CiudadDTO(
                servicio.getCiudad().getIdCiudad(), 
                servicio.getCiudad().getNombreCiudad()));
        }
        
        if (servicio.getModalidad() != null) {
            dto.setModalidad(new com.example.crudMindbridge.dto.ModalidadDTO(
                servicio.getModalidad().getIdModalidad(), 
                servicio.getModalidad().getNombreModalidad()));
        }
        
        // Convertir tipos de servicio
        if (servicio.getTiposServicio() != null) {
            dto.setTiposServicio(servicio.getTiposServicio().stream()
                    .map(ts -> new com.example.crudMindbridge.dto.TipoServicioDTO(
                        ts.getTipoServicio().getIdTipoServicio(), 
                        ts.getTipoServicio().getNombreTipoServicio()))
                    .collect(Collectors.toList()));
        }
        
        return dto;
    }
}