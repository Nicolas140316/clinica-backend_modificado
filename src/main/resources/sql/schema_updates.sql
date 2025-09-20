-- Script agregado: schema_updates.sql
-- Crea tablas citas y recetas, y agrega fecha_creacion_registro en recetas

CREATE TABLE IF NOT EXISTS citas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    paciente_id BIGINT NOT NULL,
    medico_id BIGINT NOT NULL,
    fecha_hora DATETIME NOT NULL,
    CONSTRAINT fk_cita_paciente FOREIGN KEY (paciente_id) REFERENCES pacientes(id),
    CONSTRAINT fk_cita_medico FOREIGN KEY (medico_id) REFERENCES medicos(id)
);

CREATE TABLE IF NOT EXISTS recetas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    cita_id BIGINT NOT NULL,
    descripcion TEXT NOT NULL,
    fecha_creacion_registro DATETIME DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_receta_cita FOREIGN KEY (cita_id) REFERENCES citas(id)
);
