package com.example.crudMindbridge.repository;

import com.example.crudMindbridge.entities.Servicio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ServicioRepository extends JpaRepository<Servicio, Integer> {
    
    // Buscar servicios por ciudad
    List<Servicio> findByCiudadIdCiudad(Integer idCiudad);
    
    // Buscar servicios por modalidad
    List<Servicio> findByModalidadIdModalidad(Integer idModalidad);
    
    // Buscar servicios por nombre
    List<Servicio> findByNombreServicioContainingIgnoreCase(String nombre);
    
    // Buscar servicios por origen
    List<Servicio> findByOrigenServicioContainingIgnoreCase(String origen);
    
    // Buscar servicios por rango de costo
    List<Servicio> findByCostoServicioBetween(Double costoMin, Double costoMax);
    
    // Buscar servicios gratuitos
    @Query("SELECT s FROM Servicio s WHERE s.costoServicio IS NULL OR s.costoServicio = 0")
    List<Servicio> findServiciosGratuitos();
    
    // Búsqueda avanzada con múltiples filtros
    @Query("SELECT s FROM Servicio s WHERE " +
           "(:idCiudad IS NULL OR s.ciudad.idCiudad = :idCiudad) AND " +
           "(:idModalidad IS NULL OR s.modalidad.idModalidad = :idModalidad) AND " +
           "(:costoMin IS NULL OR s.costoServicio >= :costoMin) AND " +
           "(:costoMax IS NULL OR s.costoServicio <= :costoMax)")
    List<Servicio> findWithFilters(@Param("idCiudad") Integer idCiudad,
                                  @Param("idModalidad") Integer idModalidad,
                                  @Param("costoMin") Double costoMin,
                                  @Param("costoMax") Double costoMax);
    
    // Contar servicios por ciudad
    long countByCiudadIdCiudad(Integer idCiudad);
    
    // Contar servicios por modalidad
    long countByModalidadIdModalidad(Integer idModalidad);
}




