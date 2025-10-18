package com.example.teacher_service.Dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@AllArgsConstructor
@NoArgsConstructor
@Data
public class TeacherResponseSj {
    private Long id;
    private String name;
    private String email;
    private String phone;
    private String department;
    private List<SubjectResponse> subject;
}
