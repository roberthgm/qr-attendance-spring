package com.asistencia.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "qr")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Qr {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_qr")
    private Integer idQr;

    @Column(name = "codigo", nullable = false, unique = true, length = 64)
    private String codigo;

    @OneToOne
    @JoinColumn(name = "id_estudiante", nullable = false, unique = true)
    private Estudiante estudiante;

    @Column(name = "estado", nullable = false, length = 12)
    private String estado;
}
