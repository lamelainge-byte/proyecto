package com.example.crudMindbridge.repository;

import com.example.crudMindbridge.entities.Articulo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ArticuloRepository extends JpaRepository<Articulo, Integer> {
    
    // Buscar artículos por psicólogo
    List<Articulo> findByPsicologoIdPsicologo(Integer idPsicologo);
    
    // Buscar artículos por título (búsqueda parcial)
    List<Articulo> findByTituloArtContainingIgnoreCase(String titulo);
    
    // Buscar artículos por subtítulo (búsqueda parcial)
    List<Articulo> findBySubtituloArtContainingIgnoreCase(String subtitulo);
    
    // Búsqueda de texto completo en título y subtítulo
    @Query("SELECT a FROM Articulo a WHERE " +
           "LOWER(a.tituloArt) LIKE LOWER(CONCAT('%', :texto, '%')) OR " +
           "LOWER(a.subtituloArt) LIKE LOWER(CONCAT('%', :texto, '%'))")
    List<Articulo> buscarPorTexto(@Param("texto") String texto);
    
    // Obtener artículos más recientes
    @Query("SELECT a FROM Articulo a ORDER BY a.idArticulo DESC")
    List<Articulo> findArticulosRecientes();
    
    // Contar artículos por psicólogo
    long countByPsicologoIdPsicologo(Integer idPsicologo);
}
