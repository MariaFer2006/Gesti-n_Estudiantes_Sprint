package com.sena.gestionestudiantes;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para el caso de uso:
 * - CU001: Registrar Estudiante
 * - CU002: Listar Estudiantes
 * - CU003: Actualizar Estudiante
 * - CU004: Eliminar Estudiante
 */
@RestController
@RequestMapping("/api/v1/estudiantes")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping
    public List<Student> listar() {
        return service.listar();
    }

    @PostMapping
    public ResponseEntity<Student> crear(@Valid @RequestBody StudentDto dto) {
        Student creado = service.crear(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @GetMapping("/{id}")
    public Student obtener(@PathVariable Long id) {
        return service.obtener(id);
    }

    @PutMapping("/{id}")
    public Student actualizar(@PathVariable Long id, @Valid @RequestBody StudentDto dto) {
        return service.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
