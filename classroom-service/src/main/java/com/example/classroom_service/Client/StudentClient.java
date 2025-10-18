package com.example.classroom_service.Client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.classroom_service.Dto.StudentResponse;

@FeignClient(name = "student-service")
public interface StudentClient {
    @GetMapping("/api/student/classroom/{classroomId}")
    List<StudentResponse> getStudentByClassroom(@PathVariable("classroomId") Long classroomId);
}
