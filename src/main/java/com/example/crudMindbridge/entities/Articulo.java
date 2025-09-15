package com.example.crudMindbridge.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "articulo")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Articulo {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer idArticulo;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_psicologo", nullable = false)
    private Psicologo psicologo;
    
    @Column(name = "imagen_art", length = 300, nullable = false)
    private String imagenArt;
    
    @Column(name = "titulo_art", length = 300, nullable = false)
    private String tituloArt;
    
    @Column(name = "subtitulo_art", length = 300, nullable = false)
    private String subtituloArt;
    
    @Column(name = "contenido_art", columnDefinition = "TEXT", nullable = false)
    private String contenidoArt;
}
