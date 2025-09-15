package com.example.crudMindbridge.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "usuario")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer idUsuario;
    
    @Column(name = "nombre_usuario", length = 150, nullable = false)
    private String nombreUsuario;
    
    @Column(name = "contrasena_usuario", length = 255, nullable = false)
    private String contrasenaUsuario;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_tipo_usuario", nullable = false)
    private TipoUsuario tipoUsuario;
    
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_psicologo")
    private Psicologo psicologo;
}
