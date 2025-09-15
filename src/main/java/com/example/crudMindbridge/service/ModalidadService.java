package com.example.crudMindbridge.service;

import com.example.crudMindbridge.dto.ModalidadDTO;
import com.example.crudMindbridge.entities.Modalidad;
import com.example.crudMindbridge.repository.ModalidadRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class ModalidadService {
    
    @Autowired
    private ModalidadRepository modalidadRepository;
    
    // Obtener todas las modalidades
    public List<ModalidadDTO> getAllModalidades() {
        return modalidadRepository.findAllByOrderByNombreModalidadAsc().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    // Obtener modalidad por ID
    public Optional<ModalidadDTO> getModalidadById(Integer id) {
        return modalidadRepository.findById(id)
                .map(this::convertToDTO);
    }
    
    // Crear nueva modalidad
    public ModalidadDTO createModalidad(ModalidadDTO modalidadDTO) {
        if (modalidadRepository.existsByNombreModalidad(modalidadDTO.getNombreModalidad())) {
            throw new RuntimeException("Ya existe una modalidad con ese nombre");
        }
        
        Modalidad modalidad = new Modalidad();
        modalidad.setNombreModalidad(modalidadDTO.getNombreModalidad());
        
        Modalidad savedModalidad = modalidadRepository.save(modalidad);
        return convertToDTO(savedModalidad);
    }
    
    // Actualizar modalidad
    public Optional<ModalidadDTO> updateModalidad(Integer id, ModalidadDTO modalidadDTO) {
        return modalidadRepository.findById(id).map(modalidad -> {
            if (!modalidad.getNombreModalidad().equals(modalidadDTO.getNombreModalidad()) && 
                modalidadRepository.existsByNombreModalidad(modalidadDTO.getNombreModalidad())) {
                throw new RuntimeException("Ya existe una modalidad con ese nombre");
            }
            
            modalidad.setNombreModalidad(modalidadDTO.getNombreModalidad());
            return convertToDTO(modalidadRepository.save(modalidad));
        });
    }
    
    // Eliminar modalidad
    public boolean deleteModalidad(Integer id) {
        if (modalidadRepository.existsById(id)) {
            modalidadRepository.deleteById(id);
            return true;
        }
        return false;
    }
    
    // Buscar modalidades por nombre
    public List<ModalidadDTO> searchModalidadesByName(String nombre) {
        return modalidadRepository.findByNombreModalidadContainingIgnoreCase(nombre).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    // Convertir entidad a DTO
    private ModalidadDTO convertToDTO(Modalidad modalidad) {
        return new ModalidadDTO(modalidad.getIdModalidad(), modalidad.getNombreModalidad());
    }
}