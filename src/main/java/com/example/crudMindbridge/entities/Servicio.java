package com.example.crudMindbridge.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Entity
@Table(name = "servicio")
@NoArgsConstructor
@AllArgsConstructor
public class Servicio {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer idServicio;

    @Column(name = "nombre_servicio", length = 255)
    private String nombreServicio;

    @Column(name = "imagen_servicio", length = 255)
    private String imagenServicio;

    @Column(name = "origen_servicio", length = 255)
    private String origenServicio;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_ciudad", nullable = false)
    private Ciudad ciudad;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_modalidad", nullable = false)
    private Modalidad modalidad;

    @Column(name = "detalles_servicio", length = 255)
    private String detallesServicio;

    @Column(name = "numero_servicio", length = 255)
    private String numeroServicio;

    @Column(name = "correo_servicio", length = 255)
    private String correoServicio;

    @Column(name = "direccion_servicio", length = 255)
    private String direccionServicio;

    @Column(name = "costo_servicio")
    private Double costoServicio;
    
    @OneToMany(mappedBy = "servicio", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ServicioTipoServicio> tiposServicio;
}
