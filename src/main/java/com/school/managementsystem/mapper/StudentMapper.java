package com.school.managementsystem.mapper;

import com.school.managementsystem.dto.StudentRequestDTO;
import com.school.managementsystem.dto.StudentResponseDTO;
import com.school.managementsystem.entity.Student;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {
    public Student toEntity(StudentRequestDTO dto){
        Student student = new Student();
        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        student.setDepartment(dto.getDepartment());
        return student;
    }

    public StudentResponseDTO toResponseDTO(Student student)
    {
        StudentResponseDTO dto = new StudentResponseDTO();
        dto.setId(student.getId());
        dto.setName(student.getName());
        dto.setEmail(student.getEmail());
        dto.setDepartment(student.getDepartment());
        return  dto;

    }
}
