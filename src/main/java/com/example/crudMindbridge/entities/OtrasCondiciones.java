package com.example.crudMindbridge.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "otras_condiciones")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OtrasCondiciones {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer idOtrasCond;
    
    @Column(name = "nombre_otras_con", length = 300, nullable = false)
    private String nombreOtrasCond;
    
    @OneToMany(mappedBy = "otrasCondiciones", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<PsicologoCondicion> psicologos;
}
