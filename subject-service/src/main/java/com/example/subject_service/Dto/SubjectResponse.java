package com.example.subject_service.Dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SubjectResponse {
    private Long id;
    private String subjectName;
    private int credit;
    private TeacherResponse teacher;
}