package com.example.classroom_service.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class TeacherResponse {
    private Long id;
    private String name;
    private String email;
    private String phone;
    private String department;
}
