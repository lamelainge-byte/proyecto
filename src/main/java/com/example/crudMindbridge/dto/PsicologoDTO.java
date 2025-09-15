package com.example.crudMindbridge.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PsicologoDTO {
    
    private Integer idPsicologo;
    private String imagen;
    private String nombrePsicologo;
    private CiudadDTO ciudad;
    private ModalidadDTO modalidad;
    private BigDecimal costoPsicologo;
    private EspecialidadDTO especialidad;
    private String numeroPsicologo;
    private String correoPsicologo;
    private OtrasCondicionesDTO otrasCondiciones;
    private String tarjetaPsicologo;
    private String tarjetaEntidad;
    private String horarioPsicologo;
    private List<EspecialidadDTO> especialidades;
    private List<OtrasCondicionesDTO> condiciones;
    private List<ArticuloDTO> articulos;
}
