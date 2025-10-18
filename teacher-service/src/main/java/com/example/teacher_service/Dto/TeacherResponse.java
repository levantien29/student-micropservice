package com.example.teacher_service.Dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TeacherResponse {
    private Long id;
    private String name;
    private String email;
    private String phone;
    private String department;
}
