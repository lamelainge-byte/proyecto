package com.example.crudMindbridge.repository;

import com.example.crudMindbridge.entities.OtrasCondiciones;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OtrasCondicionesRepository extends JpaRepository<OtrasCondiciones, Integer> {
    
    // Buscar condición por nombre
    Optional<OtrasCondiciones> findByNombreOtrasCond(String nombreOtrasCond);
    
    // Buscar condiciones que contengan un texto específico
    List<OtrasCondiciones> findByNombreOtrasCondContainingIgnoreCase(String nombre);
    
    // Verificar si existe una condición por nombre
    boolean existsByNombreOtrasCond(String nombreOtrasCond);
}
