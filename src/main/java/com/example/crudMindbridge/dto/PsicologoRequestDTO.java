package com.example.crudMindbridge.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PsicologoRequestDTO {
    
    private String imagen;
    private String nombrePsicologo;
    private Integer idCiudad;
    private Integer idModalidad;
    private BigDecimal costoPsicologo;
    private Integer idEspecialidad;
    private String numeroPsicologo;
    private String correoPsicologo;
    private Integer idOtrasCond;
    private String tarjetaPsicologo;
    private String tarjetaEntidad;
    private String horarioPsicologo;
    private List<Integer> especialidadesIds;
    private List<Integer> condicionesIds;
}
