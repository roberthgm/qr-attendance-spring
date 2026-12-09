package com.asistencia.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "secciones")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Seccion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_seccion")
    private Integer idSeccion;

    @Column(name = "codigo", nullable = false, unique = true, length = 20)
    private String codigo;

    @Column(name = "nombre", nullable = false, length = 10)
    private String nombre;

    @ManyToOne
    @JoinColumn(name = "id_grado")
    private Grado grado;

    @OneToMany(mappedBy = "seccion")
    private List<Estudiante> estudiantes;
}
