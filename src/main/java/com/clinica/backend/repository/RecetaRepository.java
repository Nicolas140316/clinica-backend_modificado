package com.clinica.backend.repository;

import com.clinica.backend.entity.Receta;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RecetaRepository extends JpaRepository<Receta, Long> {
    List<Receta> findAllByOrderByFechaCreacionRegistroDesc();
}
