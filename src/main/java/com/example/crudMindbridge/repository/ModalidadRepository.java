package com.example.crudMindbridge.repository;

import com.example.crudMindbridge.entities.Modalidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ModalidadRepository extends JpaRepository<Modalidad, Integer> {
    
    // Buscar modalidad por nombre
    Optional<Modalidad> findByNombreModalidad(String nombreModalidad);
    
    // Buscar modalidades que contengan un texto específico
    List<Modalidad> findByNombreModalidadContainingIgnoreCase(String nombre);
    
    // Verificar si existe una modalidad por nombre
    boolean existsByNombreModalidad(String nombreModalidad);
    
    // Ordenar modalidades por nombre
    List<Modalidad> findAllByOrderByNombreModalidadAsc();
}
