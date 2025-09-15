package com.example.crudMindbridge.repository;

import com.example.crudMindbridge.entities.ServicioTipoServicio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ServicioTipoServicioRepository extends JpaRepository<ServicioTipoServicio, Integer> {
    
    // Buscar tipos de servicio de un servicio específico
    List<ServicioTipoServicio> findByServicioIdServicio(Integer idServicio);
    
    // Buscar servicios de un tipo específico
    List<ServicioTipoServicio> findByTipoServicioIdTipoServicio(Integer idTipoServicio);
    
    // Verificar si un servicio tiene un tipo específico
    boolean existsByServicioIdServicioAndTipoServicioIdTipoServicio(Integer idServicio, Integer idTipoServicio);
    
    // Eliminar todos los tipos de servicio de un servicio
    void deleteByServicioIdServicio(Integer idServicio);
}
