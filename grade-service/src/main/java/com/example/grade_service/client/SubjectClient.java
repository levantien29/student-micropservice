package com.example.grade_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.grade_service.Dto.SubjectResponse;


@FeignClient(name = "subject-service")
public interface SubjectClient {
    @GetMapping("/api/subject/{id}")
    SubjectResponse getSubjectById(@PathVariable("id") Long id);
}
