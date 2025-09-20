2. Gestión de citas (cita-paciente-médico)
- Endpoint: POST /citas → Crea una nueva cita proporcionando paciente.id, medico.id y fechaHora.
- Endpoint: GET /citas/recientes → Muestra primero las citas más recientes.

3. Gestión de recetas
- Endpoint: POST /recetas → Crea una receta vinculada a una cita.
- Endpoint: GET /recetas → Lista todas las recetas, ordenadas de la más reciente a la más antigua.

4. Base de datos
- Se ha añadido el script src/main/resources/sql/schema_updates.sql para crear las tablas citas y recetas.

## Instalación y ejecución

1. Ajusta la configuración de la base de datos en src/main/resources/application.properties (URL, usuario, contraseña).
2. Ejecuta el script SQL de src/main/resources/sql/schema_updates.sql en tu base de datos antes de iniciar la aplicación, o permite que JPA cree las tablas automáticamente.
3. Levanta el proyecto con:

bash
mvn spring-boot:run


## Ejemplos de uso con curl

Listar pacientes ordenados:
bash
curl -X GET http://localhost:8080/pacientes/ordenados


Crear una cita (recuerda que solo se envían los IDs del paciente y del médico):
bash
curl -X POST http://localhost:8080/citas \
-H "Content-Type: application/json" \
-d '{"paciente":{"id":1},"medico":{"id":1},"fechaHora":"2025-09-21T15:00:00"}'


Listar citas recientes:
bash
curl -X GET http://localhost:8080/citas/recientes


Crear una receta:
bash
curl -X POST http://localhost:8080/recetas \
-H "Content-Type: application/json" \
-d '{"cita":{"id":1},"descripcion":"Tomar paracetamol cada 8 horas"}'


Enumerar recetas:
bash
curl -X GET http://localhost:8080/recetas


---

Autor: Equipo de Desarrollo - Clínica de Backend