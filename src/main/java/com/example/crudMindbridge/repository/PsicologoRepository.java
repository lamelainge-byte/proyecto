package com.example.crudMindbridge.repository;

import com.example.crudMindbridge.entities.Psicologo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PsicologoRepository extends JpaRepository<Psicologo, Integer> {
    
    // Buscar psicólogos por ciudad
    List<Psicologo> findByCiudadIdCiudad(Integer idCiudad);
    
    // Buscar psicólogos por modalidad
    List<Psicologo> findByModalidadIdModalidad(Integer idModalidad);
    
    // Buscar psicólogos por especialidad
    List<Psicologo> findByEspecialidadIdEspecialidad(Integer idEspecialidad);
    
    // Buscar psicólogos por rango de costo
    List<Psicologo> findByCostoPsicologoBetween(java.math.BigDecimal costoMin, java.math.BigDecimal costoMax);
    
    // Buscar psicólogos por nombre (búsqueda parcial)
    List<Psicologo> findByNombrePsicologoContainingIgnoreCase(String nombre);
    
    // Buscar psicólogos por correo
    Optional<Psicologo> findByCorreoPsicologo(String correo);
    
    // Buscar psicólogos por número de teléfono
    Optional<Psicologo> findByNumeroPsicologo(String numero);
    
    // Búsqueda avanzada con múltiples filtros
    @Query("SELECT p FROM Psicologo p WHERE " +
           "(:idCiudad IS NULL OR p.ciudad.idCiudad = :idCiudad) AND " +
           "(:idModalidad IS NULL OR p.modalidad.idModalidad = :idModalidad) AND " +
           "(:idEspecialidad IS NULL OR p.especialidad.idEspecialidad = :idEspecialidad) AND " +
           "(:costoMin IS NULL OR p.costoPsicologo >= :costoMin) AND " +
           "(:costoMax IS NULL OR p.costoPsicologo <= :costoMax)")
    List<Psicologo> findWithFilters(@Param("idCiudad") Integer idCiudad,
                                   @Param("idModalidad") Integer idModalidad,
                                   @Param("idEspecialidad") Integer idEspecialidad,
                                   @Param("costoMin") java.math.BigDecimal costoMin,
                                   @Param("costoMax") java.math.BigDecimal costoMax);
    
    // Contar psicólogos por ciudad
    long countByCiudadIdCiudad(Integer idCiudad);
    
    // Contar psicólogos por modalidad
    long countByModalidadIdModalidad(Integer idModalidad);
    
    // Obtener psicólogos válidos (evitando id_otras_cond = 0)
    @Query(value = "SELECT * FROM psicologo WHERE id_otras_cond IS NOT NULL AND id_otras_cond > 0", nativeQuery = true)
    List<Psicologo> findValidPsicologos();
    
    // Obtener todos los psicólogos (método alternativo)
    @Query(value = "SELECT * FROM psicologo", nativeQuery = true)
    List<Psicologo> findAllPsicologos();
}
