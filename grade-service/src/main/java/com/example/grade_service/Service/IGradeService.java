package com.example.grade_service.Service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.example.grade_service.Dto.GradeRequest;
import com.example.grade_service.Dto.GradeResponse;

public interface IGradeService {
    Page<GradeResponse> getAll(Pageable pageable);
    GradeResponse getById(Long id);
    GradeResponse create(GradeRequest request);
    GradeResponse update(GradeRequest request, Long id);
    void delete(Long id);
}
