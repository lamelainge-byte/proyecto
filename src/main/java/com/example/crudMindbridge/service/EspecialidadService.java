package com.example.crudMindbridge.service;

import com.example.crudMindbridge.dto.EspecialidadDTO;
import com.example.crudMindbridge.entities.Especialidad;
import com.example.crudMindbridge.repository.EspecialidadRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class EspecialidadService {
    
    @Autowired
    private EspecialidadRepository especialidadRepository;
    
    // Obtener todas las especialidades
    public List<EspecialidadDTO> getAllEspecialidades() {
        return especialidadRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    // Obtener especialidad por ID
    public Optional<EspecialidadDTO> getEspecialidadById(Integer id) {
        return especialidadRepository.findById(id)
                .map(this::convertToDTO);
    }
    
    // Crear nueva especialidad
    public EspecialidadDTO createEspecialidad(EspecialidadDTO especialidadDTO) {
        if (especialidadRepository.existsByNombreEspecialidad(especialidadDTO.getNombreEspecialidad())) {
            throw new RuntimeException("Ya existe una especialidad con ese nombre");
        }
        
        Especialidad especialidad = new Especialidad();
        especialidad.setNombreEspecialidad(especialidadDTO.getNombreEspecialidad());
        
        Especialidad savedEspecialidad = especialidadRepository.save(especialidad);
        return convertToDTO(savedEspecialidad);
    }
    
    // Actualizar especialidad
    public Optional<EspecialidadDTO> updateEspecialidad(Integer id, EspecialidadDTO especialidadDTO) {
        return especialidadRepository.findById(id).map(especialidad -> {
            if (!especialidad.getNombreEspecialidad().equals(especialidadDTO.getNombreEspecialidad()) && 
                especialidadRepository.existsByNombreEspecialidad(especialidadDTO.getNombreEspecialidad())) {
                throw new RuntimeException("Ya existe una especialidad con ese nombre");
            }
            
            especialidad.setNombreEspecialidad(especialidadDTO.getNombreEspecialidad());
            return convertToDTO(especialidadRepository.save(especialidad));
        });
    }
    
    // Eliminar especialidad
    public boolean deleteEspecialidad(Integer id) {
        if (especialidadRepository.existsById(id)) {
            especialidadRepository.deleteById(id);
            return true;
        }
        return false;
    }
    
    // Buscar especialidades por nombre
    public List<EspecialidadDTO> searchEspecialidadesByName(String nombre) {
        return especialidadRepository.findByNombreEspecialidadContainingIgnoreCase(nombre).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    // Convertir entidad a DTO
    private EspecialidadDTO convertToDTO(Especialidad especialidad) {
        return new EspecialidadDTO(especialidad.getIdEspecialidad(), especialidad.getNombreEspecialidad());
    }
}
