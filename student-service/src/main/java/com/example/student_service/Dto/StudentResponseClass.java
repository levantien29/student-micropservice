package com.example.student_service.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class StudentResponseClass {
    private Long id;
    private String name;
    private String email;
    private String address;
    private String gender;
    private String studentCode;
    private String phone;

    private ClassRoomResponse classroom;
}
