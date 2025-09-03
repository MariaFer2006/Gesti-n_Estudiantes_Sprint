package com.sena.gestionestudiantes;

/**
 * Mapper manual para transformar entre Student y StudentDto.
 */
public class StudentMapper {

    public static Student toEntity(StudentDto dto) {
        Student s = new Student();
        s.setNombre(dto.getNombre());
        s.setApellido(dto.getApellido());
        s.setEmail(dto.getEmail());
        return s;
    }

    public static void updateEntity(StudentDto dto, Student s) {
        if (dto.getNombre() != null) s.setNombre(dto.getNombre());
        if (dto.getApellido() != null) s.setApellido(dto.getApellido());
        if (dto.getEmail() != null) s.setEmail(dto.getEmail());
    }
}
