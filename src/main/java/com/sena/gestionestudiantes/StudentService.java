package com.sena.gestionestudiantes;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Capa de servicio con reglas de negocio simples.
 */
@Service
@Transactional
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public List<Student> listar() {
        return repository.findAll();
    }

    public Student crear(StudentDto dto) {
        // Regla de negocio: evitar duplicados por email
        repository.findByEmail(dto.getEmail()).ifPresent(s -> {
            throw new IllegalArgumentException("Ya existe un estudiante con ese email");
        });
        return repository.save(StudentMapper.toEntity(dto));
    }

    public Student obtener(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Estudiante no encontrado"));
    }

    public Student actualizar(Long id, StudentDto dto) {
        Student s = obtener(id);
        StudentMapper.updateEntity(dto, s);
        return repository.save(s);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
