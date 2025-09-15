package com.example.crudMindbridge.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "psicologo_condicion")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PsicologoCondicion {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer idPsicoCond;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_psicologo", nullable = false)
    private Psicologo psicologo;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_otras_cond", nullable = false)
    private OtrasCondiciones otrasCondiciones;
}
