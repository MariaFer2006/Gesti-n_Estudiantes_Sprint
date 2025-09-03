# Gestión de Estudiantes (Módulo Web) — Spring Boot

Este módulo implementa los casos de uso básicos del sistema de gestión de estudiantes, desarrollado como parte de la evidencia GA7-220501096-AA3-EV01.

------------------------------------------------------------
ARTEFACTOS DEL CICLO DE VIDA ALINEADOS
------------------------------------------------------------
- Casos de uso:
  CU001 Registrar Estudiante
  CU002 Listar Estudiantes
  CU003 Actualizar Estudiante
  CU004 Eliminar Estudiante

- Historias de usuario:
  - Como usuario del sistema, quiero registrar estudiantes con nombre, apellido y correo para mantener el control de la matrícula.
  - Como usuario del sistema, quiero listar estudiantes para consultar información rápidamente.
  - Como usuario del sistema, quiero actualizar los datos de un estudiante en caso de cambios.
  - Como usuario del sistema, quiero eliminar estudiantes cuando ya no hagan parte del sistema.

- Diagrama de clases (extracto):
  Entidad "Student" como clase principal.
  Capas: Repository, Service, Controller.

- Diseños/Prototipos:
  La API REST puede consumirse desde Postman o integrarse con un frontend (Thymeleaf/React).

- Plan de trabajo:
  Basado en la estructura de paquetes y control de versiones en GitHub.

------------------------------------------------------------
REQUISITOS
------------------------------------------------------------
- JDK 17
- Maven 3.9+
- (Opcional) Postman para pruebas

------------------------------------------------------------
EJECUTAR EL PROYECTO
------------------------------------------------------------
Desde la carpeta del proyecto ejecutar:

mvn spring-boot:run

Accesos:
- API: http://localhost:8080/api/v1/estudiantes
- Swagger UI: http://localhost:8080/swagger-ui.html
- H2 Console: http://localhost:8080/h2-console
  JDBC URL: jdbc:h2:mem:estudiantesdb
  User: sa
  Password: (vacío)

------------------------------------------------------------
ENDPOINTS REST
------------------------------------------------------------
- GET    /api/v1/estudiantes        -> listar estudiantes
- POST   /api/v1/estudiantes        -> crear estudiante
- GET    /api/v1/estudiantes/{id}   -> obtener estudiante por ID
- PUT    /api/v1/estudiantes/{id}   -> actualizar estudiante
- DELETE /api/v1/estudiantes/{id}   -> eliminar estudiante

------------------------------------------------------------
EJEMPLO DE USO (POST)
------------------------------------------------------------
Entrada JSON:
{
  "nombre": "Ana",
  "apellido": "Pérez",
  "email": "ana.perez@example.com"
}

Respuesta JSON:
{
  "id": 1,
  "nombre": "Ana",
  "apellido": "Pérez",
  "email": "ana.perez@example.com"
}

------------------------------------------------------------
AUTOR
------------------------------------------------------------
María Fernanda Herazo Escobar
