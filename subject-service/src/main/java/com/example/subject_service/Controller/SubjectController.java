package com.example.subject_service.Controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.subject_service.Dto.SubjectRequest;
import com.example.subject_service.Dto.SubjectResponse;
import com.example.subject_service.Dto.SubjectResponseAll;
import com.example.subject_service.Dto.SubjectSearchRequest;
import com.example.subject_service.Service.ISubjectService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/subject")
public class SubjectController {

    private final ISubjectService service;

    @GetMapping
    public ResponseEntity<Page<SubjectResponseAll>> getAllSubjects(Pageable pageable) {
        return ResponseEntity.ok(service.getAll(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<SubjectResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<SubjectResponse> create(@Valid @RequestBody SubjectRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SubjectResponse> update(@Valid @RequestBody SubjectRequest request, @PathVariable Long id) {
        return ResponseEntity.ok(service.update(request, id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/search")
    public ResponseEntity<Page<SubjectResponse>> search(@RequestBody SubjectSearchRequest request, Pageable pageable) {
        return ResponseEntity.ok(service.searchRequest(request, pageable));
    }

    @GetMapping("/teacher/{teacherId}")
    public ResponseEntity<List<SubjectResponseAll>> getSubjectByTeacher(@PathVariable Long teacherId){
        return ResponseEntity.ok(service.getSubjectByTeacher(teacherId));
    }
}
