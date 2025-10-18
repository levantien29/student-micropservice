package com.example.subject_service.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class SubjectResponseAll {
    private Long id;
    private String subjectName;
    private int credit;
}
