package com.example.teacher_service.Dto;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TeacherSearchRequest {
    private String name;
    private String email;
    private String department;
    private String phone;
}