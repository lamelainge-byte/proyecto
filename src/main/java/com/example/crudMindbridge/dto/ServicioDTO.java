package com.example.crudMindbridge.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ServicioDTO {
    
    private Integer idServicio;
    private String nombreServicio;
    private String imagenServicio;
    private String origenServicio;
    private CiudadDTO ciudad;
    private ModalidadDTO modalidad;
    private String detallesServicio;
    private String numeroServicio;
    private String correoServicio;
    private String direccionServicio;
    private Double costoServicio;
    private List<TipoServicioDTO> tiposServicio;
}
