package com.example.crudMindbridge.repository;

import com.example.crudMindbridge.entities.TipoServicio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TipoServicioRepository extends JpaRepository<TipoServicio, Integer> {
    
    // Buscar tipo de servicio por nombre
    Optional<TipoServicio> findByNombreTipoServicio(String nombreTipoServicio);
    
    // Buscar tipos de servicio que contengan un texto específico
    List<TipoServicio> findByNombreTipoServicioContainingIgnoreCase(String nombre);
    
    // Verificar si existe un tipo de servicio por nombre
    boolean existsByNombreTipoServicio(String nombreTipoServicio);
}
