package com.example.classroom_service.Dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class ClassRoomResponseSt {
     private Long id;
    private String className;
    private String department;
    private Integer year;
    
    private List<StudentResponse> students;
    private TeacherResponse teacher;
}
