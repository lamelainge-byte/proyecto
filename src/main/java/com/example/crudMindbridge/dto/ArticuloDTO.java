package com.example.crudMindbridge.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ArticuloDTO {
    
    private Integer idArticulo;
    private Integer idPsicologo;
    private String imagenArt;
    private String tituloArt;
    private String subtituloArt;
    private String contenidoArt;
}
