package com.clinica.backend.controller;

import com.clinica.backend.entity.Cita;
import com.clinica.backend.repository.CitaRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/citas")
public class CitaController {
    private final CitaRepository repo;

    public CitaController(CitaRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public Cita crear(@RequestBody Cita cita) {
        return repo.save(cita);
    }

    @GetMapping("/recientes")
    public List<Cita> listarRecientes() {
        return repo.findAllByOrderByFechaHoraDesc();
    }
}
