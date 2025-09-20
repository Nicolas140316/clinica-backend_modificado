package com.clinica.backend.controller;

import com.clinica.backend.entity.Receta;
import com.clinica.backend.repository.RecetaRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/recetas")
public class RecetaController {
    private final RecetaRepository repo;

    public RecetaController(RecetaRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public Receta crear(@RequestBody Receta receta) {
        return repo.save(receta);
    }

    @GetMapping
    public List<Receta> listar() {
        return repo.findAllByOrderByFechaCreacionRegistroDesc();
    }
}
