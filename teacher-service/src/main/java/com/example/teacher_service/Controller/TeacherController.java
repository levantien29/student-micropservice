package com.example.teacher_service.Controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.teacher_service.Dto.TeacherRequest;
import com.example.teacher_service.Dto.TeacherResponse;
import com.example.teacher_service.Dto.TeacherResponseSj;
import com.example.teacher_service.Dto.TeacherSearchRequest;
import com.example.teacher_service.Service.ITeacherService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/teacher")
public class TeacherController {

    private final ITeacherService service;

    @GetMapping
    public ResponseEntity<Page<TeacherResponse>> getAllTeachers(Pageable pageable) {
        return ResponseEntity.ok(service.getAll(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TeacherResponseSj> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<TeacherResponse> create(@Valid @RequestBody TeacherRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TeacherResponse> update(@Valid @RequestBody TeacherRequest request, @PathVariable Long id) {
        return ResponseEntity.ok(service.update(request, id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/search")
    public ResponseEntity<Page<TeacherResponse>> search(@RequestBody TeacherSearchRequest request, Pageable pageable) {
        return ResponseEntity.ok(service.searchRequest(request, pageable));
    }
}
