package com.example.crudMindbridge.repository;

import com.example.crudMindbridge.entities.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    
    // Buscar usuario por nombre de usuario
    Optional<Usuario> findByNombreUsuario(String nombreUsuario);
    
    // Buscar usuario por correo (asumiendo que el nombre de usuario es el correo)
    Optional<Usuario> findByNombreUsuarioAndContrasenaUsuario(String nombreUsuario, String contrasena);
    
    // Buscar usuarios por tipo
    List<Usuario> findByTipoUsuarioIdTipoUsuario(Integer idTipoUsuario);
    
    // Buscar usuario por psicólogo asociado
    Optional<Usuario> findByPsicologoIdPsicologo(Integer idPsicologo);
    
    // Verificar si existe un usuario por nombre
    boolean existsByNombreUsuario(String nombreUsuario);
    
    // Buscar usuarios psicólogos
    @Query("SELECT u FROM Usuario u WHERE u.tipoUsuario.idTipoUsuario = 1")
    List<Usuario> findUsuariosPsicologos();
    
    // Buscar usuarios administradores
    @Query("SELECT u FROM Usuario u WHERE u.tipoUsuario.idTipoUsuario = 2")
    List<Usuario> findUsuariosAdministradores();
}
