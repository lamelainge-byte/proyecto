package com.example.crudMindbridge.repository;

import com.example.crudMindbridge.entities.Especialidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EspecialidadRepository extends JpaRepository<Especialidad, Integer> {
    
    // Buscar especialidad por nombre
    Optional<Especialidad> findByNombreEspecialidad(String nombreEspecialidad);
    
    // Buscar especialidades que contengan un texto específico
    List<Especialidad> findByNombreEspecialidadContainingIgnoreCase(String nombre);
    
    // Verificar si existe una especialidad por nombre
    boolean existsByNombreEspecialidad(String nombreEspecialidad);
}
