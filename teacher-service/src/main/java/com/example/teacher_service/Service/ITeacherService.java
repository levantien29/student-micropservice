package com.example.teacher_service.Service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.example.teacher_service.Dto.TeacherRequest;
import com.example.teacher_service.Dto.TeacherResponse;
import com.example.teacher_service.Dto.TeacherResponseSj;
import com.example.teacher_service.Dto.TeacherSearchRequest;

public interface ITeacherService {
    Page<TeacherResponse> getAll(Pageable pageable);
    TeacherResponseSj getById(Long id);
    TeacherResponse create(TeacherRequest request);
    TeacherResponse update(TeacherRequest request, Long id);
    void delete(Long id);
    Page<TeacherResponse> searchRequest(TeacherSearchRequest request, Pageable pageable);
}
