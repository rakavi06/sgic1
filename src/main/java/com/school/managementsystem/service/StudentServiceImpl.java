package com.school.managementsystem.service;


import com.school.managementsystem.dto.StudentRequestDTO;
import com.school.managementsystem.dto.StudentResponseDTO;
import com.school.managementsystem.entity.Student;
import com.school.managementsystem.mapper.StudentMapper;
import com.school.managementsystem.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    public StudentServiceImpl(StudentRepository studentRepository,StudentMapper studentMapper) {
        this.studentRepository = studentRepository;
        this.studentMapper = studentMapper;
    }

        @Override
        public StudentResponseDTO createStudent(StudentRequestDTO dto)
        {
            Student student = studentMapper.toEntity(dto);
            Student savedStudent = studentRepository.save(student);
            return studentMapper.toResponseDTO(savedStudent);

        }

}
