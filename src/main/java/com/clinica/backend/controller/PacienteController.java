package com.clinica.backend.controller;

import com.clinica.backend.entity.Paciente;
import com.clinica.backend.repository.PacienteRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {
    private final PacienteRepository repo;

    public PacienteController(PacienteRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/ordenados")
    public List<Paciente> listarOrdenados() {
        return repo.findAllByOrderByFechaNacimientoAsc();
    }
}
