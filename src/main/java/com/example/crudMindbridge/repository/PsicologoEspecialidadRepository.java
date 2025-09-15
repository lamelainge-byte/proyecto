package com.example.crudMindbridge.repository;

import com.example.crudMindbridge.entities.PsicologoEspecialidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PsicologoEspecialidadRepository extends JpaRepository<PsicologoEspecialidad, Integer> {
    
    // Buscar especialidades de un psicólogo
    List<PsicologoEspecialidad> findByPsicologoIdPsicologo(Integer idPsicologo);
    
    // Buscar psicólogos con una especialidad específica
    List<PsicologoEspecialidad> findByEspecialidadIdEspecialidad(Integer idEspecialidad);
    
    // Verificar si un psicólogo tiene una especialidad específica
    boolean existsByPsicologoIdPsicologoAndEspecialidadIdEspecialidad(Integer idPsicologo, Integer idEspecialidad);
    
    // Eliminar todas las especialidades de un psicólogo
    void deleteByPsicologoIdPsicologo(Integer idPsicologo);
    
    // Buscar psicólogos con múltiples especialidades
    @Query("SELECT pe FROM PsicologoEspecialidad pe WHERE pe.psicologo.idPsicologo IN " +
           "(SELECT pe2.psicologo.idPsicologo FROM PsicologoEspecialidad pe2 " +
           "WHERE pe2.especialidad.idEspecialidad IN :especialidades " +
           "GROUP BY pe2.psicologo.idPsicologo " +
           "HAVING COUNT(DISTINCT pe2.especialidad.idEspecialidad) = :count)")
    List<PsicologoEspecialidad> findPsicologosWithAllEspecialidades(@Param("especialidades") List<Integer> especialidades, 
                                                                   @Param("count") Long count);
}
