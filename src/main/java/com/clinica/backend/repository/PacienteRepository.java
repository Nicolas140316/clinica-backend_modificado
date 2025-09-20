package com.clinica.backend.repository;

import com.clinica.backend.entity.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {
    List<Paciente> findAllByOrderByFechaNacimientoAsc();
}
