package com.school.managementsystem.dto;


import lombok.Data;

@Data
public class StudentResponseDTO {
    private Long id;
    private String name;
    private String email;
    private String department;
}
