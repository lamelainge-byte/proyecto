package com.example.crudMindbridge.repository;

import com.example.crudMindbridge.entities.TipoUsuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TipoUsuarioRepository extends JpaRepository<TipoUsuario, Integer> {
    
    // Buscar tipo de usuario por nombre
    Optional<TipoUsuario> findByNombreTipoUsuario(String nombreTipoUsuario);
    
    // Verificar si existe un tipo de usuario por nombre
    boolean existsByNombreTipoUsuario(String nombreTipoUsuario);
}
