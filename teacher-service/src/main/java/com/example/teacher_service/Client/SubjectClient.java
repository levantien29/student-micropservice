package com.example.teacher_service.Client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.teacher_service.Dto.SubjectResponse;

@FeignClient("subject-service")
public interface SubjectClient {
    @GetMapping("/api/subject/teacher/{teacherId}")
    List<SubjectResponse> getSubjectByTeacher(@PathVariable ("teacherId") Long teacherId);
}
