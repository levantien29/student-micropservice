package com.example.student_service.Controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.student_service.Dto.StudentRequest;
import com.example.student_service.Dto.StudentResponse;
import com.example.student_service.Dto.StudentResponseClass;
import com.example.student_service.Dto.StudentSearch;
import com.example.student_service.Service.IStudentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/student")
@RequiredArgsConstructor
public class StudentController {
    private final IStudentService service;

    @GetMapping
    public ResponseEntity<Page<StudentResponse>> getAll(Pageable pageable){
        return ResponseEntity.ok(service.getAll(pageable));
    }

   @GetMapping("/{id}")
    public ResponseEntity<StudentResponseClass> getById(@PathVariable Long id){
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<StudentResponseClass> create(@Valid @RequestBody StudentRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createStudent(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentResponseClass> update(@Valid @RequestBody StudentRequest request, @PathVariable Long id){
        return ResponseEntity.ok(service.updateStudent(request, id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/search")
    public ResponseEntity<Page<StudentResponse>> search(@RequestBody StudentSearch search, Pageable pageable){
        return ResponseEntity.ok(service.searchStudent(search, pageable));
    }
    
    @GetMapping("/classroom/{classroomId}")
    public ResponseEntity<List<StudentResponse>> getStudentsByClassroom(
            @PathVariable Long classroomId) {
        List<StudentResponse> students = service.getStudentsByClassroom(classroomId);
        return ResponseEntity.ok(students);
    }
}
