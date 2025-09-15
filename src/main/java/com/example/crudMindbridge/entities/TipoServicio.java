package com.example.crudMindbridge.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "tipo_servicio")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TipoServicio {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer idTipoServicio;
    
    @Column(name = "nombre_tipo_servicio", length = 300, nullable = false)
    private String nombreTipoServicio;
    
    @OneToMany(mappedBy = "tipoServicio", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ServicioTipoServicio> servicios;
}
