package com.example.crudMindbridge.repository;

import com.example.crudMindbridge.entities.Ciudad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CiudadRepository extends JpaRepository<Ciudad, Integer> {
    
    // Buscar ciudad por nombre
    Optional<Ciudad> findByNombreCiudad(String nombreCiudad);
    
    // Buscar ciudades que contengan un texto específico
    List<Ciudad> findByNombreCiudadContainingIgnoreCase(String nombre);
    
    // Verificar si existe una ciudad por nombre
    boolean existsByNombreCiudad(String nombreCiudad);
    
    // Ordenar ciudades por nombre
    List<Ciudad> findAllByOrderByNombreCiudadAsc();
}
