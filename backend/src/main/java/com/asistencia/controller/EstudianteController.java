package com.asistencia.controller;

import com.asistencia.model.Estudiante;
import com.asistencia.repository.EstudianteRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteController {
    private final EstudianteRepository repo;
    public EstudianteController(EstudianteRepository repo) { this.repo = repo; }

    @GetMapping
    public List<Estudiante> listar() { return repo.findAll(); }
}
