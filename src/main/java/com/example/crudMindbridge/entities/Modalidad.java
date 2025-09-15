package com.example.crudMindbridge.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Entity
@Table(name = "modalidad")
@NoArgsConstructor
@AllArgsConstructor
public class Modalidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer idModalidad;

    @Column(name = "nombre_modalidad", length = 255)
    private String nombreModalidad;
    
    @OneToMany(mappedBy = "modalidad", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Psicologo> psicologos;
    
    @OneToMany(mappedBy = "modalidad", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Servicio> servicios;
}
