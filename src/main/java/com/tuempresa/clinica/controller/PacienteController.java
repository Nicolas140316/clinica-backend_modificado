package com.tuempresa.clinica.controller;

import com.tuempresa.clinica.model.Paciente;
import com.tuempresa.clinica.service.PacienteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pacientes")
public class PacienteController {

    private final PacienteService pacienteService;

    public PacienteController(PacienteService pacienteService) {
        this.pacienteService = pacienteService;
    }

    @GetMapping
    public ResponseEntity<List<Paciente>> listarTodos() {
        return ResponseEntity.ok(pacienteService.listarTodos());
    }

    @GetMapping("/{numeroDocumento}")
    public ResponseEntity<?> buscarPorNumeroDocumento(@PathVariable String numeroDocumento) {
        return pacienteService.buscarPorNumeroDocumento(numeroDocumento)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(404).body("Paciente no encontrado"));
    }
}
