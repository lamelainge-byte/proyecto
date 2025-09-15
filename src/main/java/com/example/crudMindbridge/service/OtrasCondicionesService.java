package com.example.crudMindbridge.service;

import com.example.crudMindbridge.dto.OtrasCondicionesDTO;
import com.example.crudMindbridge.entities.OtrasCondiciones;
import com.example.crudMindbridge.repository.OtrasCondicionesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class OtrasCondicionesService {
    
    @Autowired
    private OtrasCondicionesRepository otrasCondicionesRepository;
    
    // Obtener todas las condiciones
    public List<OtrasCondicionesDTO> getAllCondiciones() {
        return otrasCondicionesRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    // Obtener condición por ID
    public Optional<OtrasCondicionesDTO> getCondicionById(Integer id) {
        return otrasCondicionesRepository.findById(id)
                .map(this::convertToDTO);
    }
    
    // Crear nueva condición
    public OtrasCondicionesDTO createCondicion(OtrasCondicionesDTO condicionDTO) {
        if (otrasCondicionesRepository.existsByNombreOtrasCond(condicionDTO.getNombreOtrasCond())) {
            throw new RuntimeException("Ya existe una condición con ese nombre");
        }
        
        OtrasCondiciones condicion = new OtrasCondiciones();
        condicion.setNombreOtrasCond(condicionDTO.getNombreOtrasCond());
        
        OtrasCondiciones savedCondicion = otrasCondicionesRepository.save(condicion);
        return convertToDTO(savedCondicion);
    }
    
    // Actualizar condición
    public Optional<OtrasCondicionesDTO> updateCondicion(Integer id, OtrasCondicionesDTO condicionDTO) {
        return otrasCondicionesRepository.findById(id).map(condicion -> {
            if (!condicion.getNombreOtrasCond().equals(condicionDTO.getNombreOtrasCond()) && 
                otrasCondicionesRepository.existsByNombreOtrasCond(condicionDTO.getNombreOtrasCond())) {
                throw new RuntimeException("Ya existe una condición con ese nombre");
            }
            
            condicion.setNombreOtrasCond(condicionDTO.getNombreOtrasCond());
            return convertToDTO(otrasCondicionesRepository.save(condicion));
        });
    }
    
    // Eliminar condición
    public boolean deleteCondicion(Integer id) {
        if (otrasCondicionesRepository.existsById(id)) {
            otrasCondicionesRepository.deleteById(id);
            return true;
        }
        return false;
    }
    
    // Buscar condiciones por nombre
    public List<OtrasCondicionesDTO> searchCondicionesByName(String nombre) {
        return otrasCondicionesRepository.findByNombreOtrasCondContainingIgnoreCase(nombre).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    // Convertir entidad a DTO
    private OtrasCondicionesDTO convertToDTO(OtrasCondiciones condicion) {
        return new OtrasCondicionesDTO(condicion.getIdOtrasCond(), condicion.getNombreOtrasCond());
    }
}
