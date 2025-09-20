package com.tuempresa.clinica.service;

import com.tuempresa.clinica.model.Paciente;
import java.util.List;
import java.util.Optional;

public interface PacienteService {
    List<Paciente> listarTodos();
    Optional<Paciente> buscarPorNumeroDocumento(String numeroDocumento);
}
