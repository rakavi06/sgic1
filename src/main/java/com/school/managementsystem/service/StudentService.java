package com.school.managementsystem.service;

import com.school.managementsystem.dto.StudentRequestDTO;
import com.school.managementsystem.dto.StudentResponseDTO;

import java.util.List;

public interface StudentService {
    StudentResponseDTO createStudent(StudentRequestDTO studentDTO);

    StudentResponseDTO getStudentById(Long id);
    List<StudentResponseDTO> getAllStudents();

}
