package com.example.grade_service.Dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@AllArgsConstructor
@NoArgsConstructor
@Data
public class GradeRequest {
    @NotNull(message = "Vui lòng thêm id sinh viên")
    private Long studentId;

    @NotNull(message = "Vui Lòng thêm id môn học")
    private Long subjectId;

    @NotNull(message = "Vui lòng nhập điểm")
    @DecimalMax(value = "10.0", message = "Điểm lớn nhất là 10")
    @DecimalMin(value = "0.0", message = "Điểm thấp nhất là 0")
    private Double score;

    @NotBlank(message = "Vui lòng nhập học kì")
    private String semester;
}
