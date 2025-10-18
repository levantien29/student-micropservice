package com.example.student_service.Service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.example.student_service.Dto.StudentRequest;
import com.example.student_service.Dto.StudentResponse;
import com.example.student_service.Dto.StudentResponseClass;
import com.example.student_service.Dto.StudentSearch;

public interface IStudentService {
    public Page<StudentResponse> getAll(Pageable pageable);
    public StudentResponseClass getById(Long id);
    public StudentResponseClass createStudent(StudentRequest request);
    public StudentResponseClass updateStudent(StudentRequest request, Long id);
    public void deleteStudent(Long id);
    public Page<StudentResponse> searchStudent(StudentSearch search, Pageable pageable);
    List<StudentResponse> getStudentsByClassroom(Long classroomId);
}
