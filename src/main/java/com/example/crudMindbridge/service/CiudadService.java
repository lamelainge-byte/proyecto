package com.example.crudMindbridge.service;

import com.example.crudMindbridge.dto.CiudadDTO;
import com.example.crudMindbridge.entities.Ciudad;
import com.example.crudMindbridge.repository.CiudadRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class CiudadService {
    
    @Autowired
    private CiudadRepository ciudadRepository;
    
    // Obtener todas las ciudades
    public List<CiudadDTO> getAllCiudades() {
        return ciudadRepository.findAllByOrderByNombreCiudadAsc().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    // Obtener ciudad por ID
    public Optional<CiudadDTO> getCiudadById(Integer id) {
        return ciudadRepository.findById(id)
                .map(this::convertToDTO);
    }
    
    // Crear nueva ciudad
    public CiudadDTO createCiudad(CiudadDTO ciudadDTO) {
        if (ciudadRepository.existsByNombreCiudad(ciudadDTO.getNombreCiudad())) {
            throw new RuntimeException("Ya existe una ciudad con ese nombre");
        }
        
        Ciudad ciudad = new Ciudad();
        ciudad.setNombreCiudad(ciudadDTO.getNombreCiudad());
        
        Ciudad savedCiudad = ciudadRepository.save(ciudad);
        return convertToDTO(savedCiudad);
    }
    
    // Actualizar ciudad
    public Optional<CiudadDTO> updateCiudad(Integer id, CiudadDTO ciudadDTO) {
        return ciudadRepository.findById(id).map(ciudad -> {
            if (!ciudad.getNombreCiudad().equals(ciudadDTO.getNombreCiudad()) && 
                ciudadRepository.existsByNombreCiudad(ciudadDTO.getNombreCiudad())) {
                throw new RuntimeException("Ya existe una ciudad con ese nombre");
            }
            
            ciudad.setNombreCiudad(ciudadDTO.getNombreCiudad());
            return convertToDTO(ciudadRepository.save(ciudad));
        });
    }
    
    // Eliminar ciudad
    public boolean deleteCiudad(Integer id) {
        if (ciudadRepository.existsById(id)) {
            ciudadRepository.deleteById(id);
            return true;
        }
        return false;
    }
    
    // Buscar ciudades por nombre
    public List<CiudadDTO> searchCiudadesByName(String nombre) {
        return ciudadRepository.findByNombreCiudadContainingIgnoreCase(nombre).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    // Convertir entidad a DTO
    private CiudadDTO convertToDTO(Ciudad ciudad) {
        return new CiudadDTO(ciudad.getIdCiudad(), ciudad.getNombreCiudad());
    }
}