package com.example.crudMindbridge.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "psicologo")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Psicologo {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer idPsicologo;
    
    @Column(name = "imagen", length = 300)
    private String imagen;
    
    @Column(name = "nombre_psicologo", length = 200, nullable = false)
    private String nombrePsicologo;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_ciudad", nullable = true)
    private Ciudad ciudad;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_modalidad", nullable = true)
    private Modalidad modalidad;
    
    @Column(name = "costo_psicologo", precision = 10, scale = 2, nullable = false)
    private BigDecimal costoPsicologo;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_especialidad", nullable = true)
    private Especialidad especialidad;
    
    @Column(name = "numero_psicologo", length = 20, nullable = false)
    private String numeroPsicologo;
    
    @Column(name = "correo_psicologo", length = 150, nullable = false)
    private String correoPsicologo;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_otras_cond", nullable = true)
    private OtrasCondiciones otrasCondiciones;
    
    @Column(name = "tarjeta_psicologo", length = 100, nullable = false)
    private String tarjetaPsicologo;
    
    @Column(name = "tarjeta_entidad", length = 200, nullable = false)
    private String tarjetaEntidad;
    
    @Column(name = "horario_psicologo", columnDefinition = "TEXT", nullable = false)
    private String horarioPsicologo;
    
    @OneToMany(mappedBy = "psicologo", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<PsicologoEspecialidad> especialidades;
    
    @OneToMany(mappedBy = "psicologo", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<PsicologoCondicion> condiciones;
    
    @OneToMany(mappedBy = "psicologo", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Articulo> articulos;
    
    @OneToOne(mappedBy = "psicologo", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Usuario usuario;
}
