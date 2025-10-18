package com.example.grade_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.grade_service.Dto.StudentResponse;


@FeignClient(name = "student-service")
public interface StudentClient {
    @GetMapping("/api/student/{id}")
    StudentResponse getStudentById(@PathVariable("id") Long id);
}
