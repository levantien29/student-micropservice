package com.example.subject_service.Dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@AllArgsConstructor
@NoArgsConstructor
@Data
public class TeacherResponse {
    private Long id;
    @JsonProperty("name")
    private String subjectName;
    private String email;
    private String phone;
    private String department;
}
