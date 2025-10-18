package com.example.classroom_service.Dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ClassRoomRequest {
    @NotBlank(message = "Tên lớp không được để trống")
    private String className;

    @NotBlank(message = "Tên khoa không được để trống")
    private String department;

    @NotNull(message = "Năm học không được để trống")
    private Integer year;

    private Long teacherId;
}
