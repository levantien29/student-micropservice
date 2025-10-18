package com.example.subject_service.Dto;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SubjectSearchRequest {
    private String subjectName;
    private Integer credit;
}
