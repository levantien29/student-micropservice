package com.example.classroom_service.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ClassRoomResponseTc {
    private Long id;
    private String className;
    private String department;
    private int year;
    private TeacherResponse teacher;
}
