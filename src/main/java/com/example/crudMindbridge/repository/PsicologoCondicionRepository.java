package com.example.crudMindbridge.repository;

import com.example.crudMindbridge.entities.PsicologoCondicion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PsicologoCondicionRepository extends JpaRepository<PsicologoCondicion, Integer> {
    
    // Buscar condiciones de un psicólogo
    List<PsicologoCondicion> findByPsicologoIdPsicologo(Integer idPsicologo);
    
    // Buscar psicólogos con una condición específica
    List<PsicologoCondicion> findByOtrasCondicionesIdOtrasCond(Integer idOtrasCond);
    
    // Verificar si un psicólogo tiene una condición específica
    boolean existsByPsicologoIdPsicologoAndOtrasCondicionesIdOtrasCond(Integer idPsicologo, Integer idOtrasCond);
    
    // Eliminar todas las condiciones de un psicólogo
    void deleteByPsicologoIdPsicologo(Integer idPsicologo);
}
