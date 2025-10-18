package com.example.grade_service.Dto;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GradeResponse {
    private Long id;
    private Double score;
    private StudentResponse student;
    private SubjectResponse subject;
    private String semester;
}
