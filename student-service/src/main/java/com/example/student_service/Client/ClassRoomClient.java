package com.example.student_service.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.student_service.Dto.ClassRoomResponse;

@FeignClient(name = "classroom-service")
public interface ClassRoomClient {
    @GetMapping("/api/classroom/{id}")
    ClassRoomResponse getClassRoomById(@PathVariable("id") Long id);
}
