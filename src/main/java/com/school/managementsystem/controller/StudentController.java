package com.school.managementsystem.controller;

import com.school.managementsystem.dto.StudentRequestDTO;
import com.school.managementsystem.dto.StudentResponseDTO;
import com.school.managementsystem.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/students")
@Tag(name = "Student Controller", description = "API to manage student operations")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    @PostMapping
    @Operation(summary = "Create/Insert a new student into the database")
    public ResponseEntity<StudentResponseDTO> createStudent (@RequestBody StudentRequestDTO requestDTO){
        StudentResponseDTO reponse = studentService.createStudent(requestDTO);
        return new ResponseEntity<>(reponse, HttpStatus.CREATED);
    }
}
