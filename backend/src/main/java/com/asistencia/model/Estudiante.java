package com.asistencia.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "estudiantes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Estudiante {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_estudiante")
    private Integer idEstudiante;

    @Column(name = "dni", nullable = false, unique = true, length = 8)
    private String dni;

    @Column(name = "nombres", nullable = false, length = 100)
    private String nombres;

    @Column(name = "apellidos", nullable = false, length = 100)
    private String apellidos;

    @Column(name = "telefono_apoderado", length = 20)
    private String telefonoApoderado;

    @Column(name = "estado", nullable = false, length = 15)
    private String estado;

    @ManyToOne
    @JoinColumn(name = "id_seccion")
    private Seccion seccion;

    @Column(name = "grupo", length = 50)
    private String grupo;

    @OneToOne(mappedBy = "estudiante")
    private Qr qr;

    @OneToMany(mappedBy = "estudiante")
    private List<Asistencia> asistencias;
}
