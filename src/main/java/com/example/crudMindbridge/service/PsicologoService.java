package com.example.crudMindbridge.service;

import com.example.crudMindbridge.dto.*;
import com.example.crudMindbridge.entities.*;
import com.example.crudMindbridge.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class PsicologoService {
    
    @Autowired
    private PsicologoRepository psicologoRepository;
    
    @Autowired
    private CiudadRepository ciudadRepository;
    
    @Autowired
    private ModalidadRepository modalidadRepository;
    
    @Autowired
    private EspecialidadRepository especialidadRepository;
    
    @Autowired
    private OtrasCondicionesRepository otrasCondicionesRepository;
    
    @Autowired
    private PsicologoEspecialidadRepository psicologoEspecialidadRepository;
    
    @Autowired
    private PsicologoCondicionRepository psicologoCondicionRepository;
    
    // Obtener todos los psicólogos
    public List<PsicologoDTO> getAllPsicologos() {
        try {
            // Usar el método alternativo que obtiene todos los psicólogos
            List<Psicologo> psicologos = psicologoRepository.findAllPsicologos();
            return psicologos.stream()
                    .map(this::convertToDTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            // Si hay error, devolver lista vacía
            return new ArrayList<>();
        }
    }
    
    // Obtener psicólogo por ID
    public Optional<PsicologoDTO> getPsicologoById(Integer id) {
        return psicologoRepository.findById(id)
                .map(this::convertToDTO);
    }
    
    // Crear nuevo psicólogo
    public PsicologoDTO createPsicologo(PsicologoRequestDTO requestDTO) {
        // Validar que las entidades relacionadas existan
        Ciudad ciudad = ciudadRepository.findById(requestDTO.getIdCiudad())
                .orElseThrow(() -> new RuntimeException("Ciudad no encontrada"));
        
        Modalidad modalidad = modalidadRepository.findById(requestDTO.getIdModalidad())
                .orElseThrow(() -> new RuntimeException("Modalidad no encontrada"));
        
        Especialidad especialidad = especialidadRepository.findById(requestDTO.getIdEspecialidad())
                .orElseThrow(() -> new RuntimeException("Especialidad no encontrada"));
        
        OtrasCondiciones otrasCondiciones = otrasCondicionesRepository.findById(requestDTO.getIdOtrasCond())
                .orElseThrow(() -> new RuntimeException("Otras condiciones no encontradas"));
        
        // Crear el psicólogo
        Psicologo psicologo = new Psicologo();
        psicologo.setImagen(requestDTO.getImagen());
        psicologo.setNombrePsicologo(requestDTO.getNombrePsicologo());
        psicologo.setCiudad(ciudad);
        psicologo.setModalidad(modalidad);
        psicologo.setCostoPsicologo(requestDTO.getCostoPsicologo());
        psicologo.setEspecialidad(especialidad);
        psicologo.setNumeroPsicologo(requestDTO.getNumeroPsicologo());
        psicologo.setCorreoPsicologo(requestDTO.getCorreoPsicologo());
        psicologo.setOtrasCondiciones(otrasCondiciones);
        psicologo.setTarjetaPsicologo(requestDTO.getTarjetaPsicologo());
        psicologo.setTarjetaEntidad(requestDTO.getTarjetaEntidad());
        psicologo.setHorarioPsicologo(requestDTO.getHorarioPsicologo());
        
        Psicologo savedPsicologo = psicologoRepository.save(psicologo);
        
        // Agregar especialidades adicionales si se proporcionan
        if (requestDTO.getEspecialidadesIds() != null && !requestDTO.getEspecialidadesIds().isEmpty()) {
            for (Integer especialidadId : requestDTO.getEspecialidadesIds()) {
                if (!especialidadId.equals(requestDTO.getIdEspecialidad())) {
                    Especialidad esp = especialidadRepository.findById(especialidadId)
                            .orElseThrow(() -> new RuntimeException("Especialidad no encontrada: " + especialidadId));
                    
                    PsicologoEspecialidad psicoEsp = new PsicologoEspecialidad();
                    psicoEsp.setPsicologo(savedPsicologo);
                    psicoEsp.setEspecialidad(esp);
                    psicologoEspecialidadRepository.save(psicoEsp);
                }
            }
        }
        
        // Agregar condiciones adicionales si se proporcionan
        if (requestDTO.getCondicionesIds() != null && !requestDTO.getCondicionesIds().isEmpty()) {
            for (Integer condicionId : requestDTO.getCondicionesIds()) {
                if (!condicionId.equals(requestDTO.getIdOtrasCond())) {
                    OtrasCondiciones cond = otrasCondicionesRepository.findById(condicionId)
                            .orElseThrow(() -> new RuntimeException("Condición no encontrada: " + condicionId));
                    
                    PsicologoCondicion psicoCond = new PsicologoCondicion();
                    psicoCond.setPsicologo(savedPsicologo);
                    psicoCond.setOtrasCondiciones(cond);
                    psicologoCondicionRepository.save(psicoCond);
                }
            }
        }
        
        return convertToDTO(savedPsicologo);
    }
    
    // Actualizar psicólogo
    public Optional<PsicologoDTO> updatePsicologo(Integer id, PsicologoRequestDTO requestDTO) {
        return psicologoRepository.findById(id).map(psicologo -> {
            // Actualizar campos básicos
            psicologo.setImagen(requestDTO.getImagen());
            psicologo.setNombrePsicologo(requestDTO.getNombrePsicologo());
            psicologo.setCostoPsicologo(requestDTO.getCostoPsicologo());
            psicologo.setNumeroPsicologo(requestDTO.getNumeroPsicologo());
            psicologo.setCorreoPsicologo(requestDTO.getCorreoPsicologo());
            psicologo.setTarjetaPsicologo(requestDTO.getTarjetaPsicologo());
            psicologo.setTarjetaEntidad(requestDTO.getTarjetaEntidad());
            psicologo.setHorarioPsicologo(requestDTO.getHorarioPsicologo());
            
            // Actualizar relaciones
            if (requestDTO.getIdCiudad() != null) {
                Ciudad ciudad = ciudadRepository.findById(requestDTO.getIdCiudad())
                        .orElseThrow(() -> new RuntimeException("Ciudad no encontrada"));
                psicologo.setCiudad(ciudad);
            }
            
            if (requestDTO.getIdModalidad() != null) {
                Modalidad modalidad = modalidadRepository.findById(requestDTO.getIdModalidad())
                        .orElseThrow(() -> new RuntimeException("Modalidad no encontrada"));
                psicologo.setModalidad(modalidad);
            }
            
            if (requestDTO.getIdEspecialidad() != null) {
                Especialidad especialidad = especialidadRepository.findById(requestDTO.getIdEspecialidad())
                        .orElseThrow(() -> new RuntimeException("Especialidad no encontrada"));
                psicologo.setEspecialidad(especialidad);
            }
            
            if (requestDTO.getIdOtrasCond() != null) {
                OtrasCondiciones otrasCondiciones = otrasCondicionesRepository.findById(requestDTO.getIdOtrasCond())
                        .orElseThrow(() -> new RuntimeException("Otras condiciones no encontradas"));
                psicologo.setOtrasCondiciones(otrasCondiciones);
            }
            
            return convertToDTO(psicologoRepository.save(psicologo));
        });
    }
    
    // Eliminar psicólogo
    public boolean deletePsicologo(Integer id) {
        if (psicologoRepository.existsById(id)) {
            // Eliminar relaciones primero
            psicologoEspecialidadRepository.deleteByPsicologoIdPsicologo(id);
            psicologoCondicionRepository.deleteByPsicologoIdPsicologo(id);
            
            psicologoRepository.deleteById(id);
            return true;
        }
        return false;
    }
    
    // Buscar psicólogos con filtros
    public List<PsicologoDTO> searchPsicologos(Integer idCiudad, Integer idModalidad, 
                                              Integer idEspecialidad, BigDecimal costoMin, 
                                              BigDecimal costoMax) {
        return psicologoRepository.findWithFilters(idCiudad, idModalidad, idEspecialidad, costoMin, costoMax)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    // Buscar psicólogos por nombre
    public List<PsicologoDTO> searchPsicologosByName(String nombre) {
        return psicologoRepository.findByNombrePsicologoContainingIgnoreCase(nombre)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    // Convertir entidad a DTO
    private PsicologoDTO convertToDTO(Psicologo psicologo) {
        PsicologoDTO dto = new PsicologoDTO();
        dto.setIdPsicologo(psicologo.getIdPsicologo());
        dto.setImagen(psicologo.getImagen());
        dto.setNombrePsicologo(psicologo.getNombrePsicologo());
        dto.setCostoPsicologo(psicologo.getCostoPsicologo());
        dto.setNumeroPsicologo(psicologo.getNumeroPsicologo());
        dto.setCorreoPsicologo(psicologo.getCorreoPsicologo());
        dto.setTarjetaPsicologo(psicologo.getTarjetaPsicologo());
        dto.setTarjetaEntidad(psicologo.getTarjetaEntidad());
        dto.setHorarioPsicologo(psicologo.getHorarioPsicologo());
        
        // Convertir relaciones
        if (psicologo.getCiudad() != null) {
            dto.setCiudad(new CiudadDTO(psicologo.getCiudad().getIdCiudad(), 
                                      psicologo.getCiudad().getNombreCiudad()));
        }
        
        if (psicologo.getModalidad() != null) {
            dto.setModalidad(new ModalidadDTO(psicologo.getModalidad().getIdModalidad(), 
                                            psicologo.getModalidad().getNombreModalidad()));
        }
        
        if (psicologo.getEspecialidad() != null) {
            dto.setEspecialidad(new EspecialidadDTO(psicologo.getEspecialidad().getIdEspecialidad(), 
                                                   psicologo.getEspecialidad().getNombreEspecialidad()));
        }
        
        if (psicologo.getOtrasCondiciones() != null) {
            dto.setOtrasCondiciones(new OtrasCondicionesDTO(psicologo.getOtrasCondiciones().getIdOtrasCond(), 
                                                           psicologo.getOtrasCondiciones().getNombreOtrasCond()));
        }
        
        // Convertir especialidades adicionales
        if (psicologo.getEspecialidades() != null) {
            dto.setEspecialidades(psicologo.getEspecialidades().stream()
                    .map(pe -> new EspecialidadDTO(pe.getEspecialidad().getIdEspecialidad(), 
                                                  pe.getEspecialidad().getNombreEspecialidad()))
                    .collect(Collectors.toList()));
        }
        
        // Convertir condiciones adicionales
        if (psicologo.getCondiciones() != null) {
            dto.setCondiciones(psicologo.getCondiciones().stream()
                    .map(pc -> new OtrasCondicionesDTO(pc.getOtrasCondiciones().getIdOtrasCond(), 
                                                      pc.getOtrasCondiciones().getNombreOtrasCond()))
                    .collect(Collectors.toList()));
        }
        
        // Convertir artículos
        if (psicologo.getArticulos() != null) {
            dto.setArticulos(psicologo.getArticulos().stream()
                    .map(articulo -> new ArticuloDTO(articulo.getIdArticulo(), 
                                                    articulo.getPsicologo().getIdPsicologo(),
                                                    articulo.getImagenArt(), 
                                                    articulo.getTituloArt(), 
                                                    articulo.getSubtituloArt(), 
                                                    articulo.getContenidoArt()))
                    .collect(Collectors.toList()));
        }
        
        return dto;
    }
    
    // Búsqueda con filtros
    public List<PsicologoDTO> searchPsicologosWithFilters(Integer ciudadId, Integer modalidadId, 
                                                         Integer especialidadId, Integer condicionId) {
        try {
            // Usar el método alternativo que obtiene todos los psicólogos
            List<Psicologo> psicologos = psicologoRepository.findAllPsicologos();
            
            return psicologos.stream()
                    .filter(psicologo -> {
                        // Filtrar por ciudad
                        if (ciudadId != null && psicologo.getCiudad() != null) {
                            if (!psicologo.getCiudad().getIdCiudad().equals(ciudadId)) {
                                return false;
                            }
                        }
                        
                        // Filtrar por modalidad
                        if (modalidadId != null && psicologo.getModalidad() != null) {
                            if (!psicologo.getModalidad().getIdModalidad().equals(modalidadId)) {
                                return false;
                            }
                        }
                        
                        // Filtrar por especialidad
                        if (especialidadId != null && psicologo.getEspecialidad() != null) {
                            if (!psicologo.getEspecialidad().getIdEspecialidad().equals(especialidadId)) {
                                return false;
                            }
                        }
                        
                        // Filtrar por condición
                        if (condicionId != null && psicologo.getOtrasCondiciones() != null) {
                            if (!psicologo.getOtrasCondiciones().getIdOtrasCond().equals(condicionId)) {
                                return false;
                            }
                        }
                        
                        return true;
                    })
                    .map(this::convertToDTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            // Si hay error, devolver lista vacía
            return new ArrayList<>();
        }
    }
}
