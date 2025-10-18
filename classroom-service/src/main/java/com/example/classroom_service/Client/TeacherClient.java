package com.example.classroom_service.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.classroom_service.Dto.TeacherResponse;

@FeignClient(name = "teacher-service")
public interface TeacherClient {
    @GetMapping("/api/teacher/{id}")
    TeacherResponse getTeacherById(@PathVariable ("id") Long id);
}
