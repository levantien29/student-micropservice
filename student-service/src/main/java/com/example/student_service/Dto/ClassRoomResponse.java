package com.example.student_service.Dto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClassRoomResponse {
    private Long id;
    private String className;
    private String department;
    private Integer year;
}
