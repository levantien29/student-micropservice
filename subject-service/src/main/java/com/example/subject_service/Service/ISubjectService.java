package com.example.subject_service.Service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.example.subject_service.Dto.SubjectRequest;
import com.example.subject_service.Dto.SubjectResponse;
import com.example.subject_service.Dto.SubjectResponseAll;
import com.example.subject_service.Dto.SubjectSearchRequest;

public interface ISubjectService {
    Page<SubjectResponseAll> getAll(Pageable pageable);
    SubjectResponse getById(Long id);
    SubjectResponse create(SubjectRequest request);
    SubjectResponse update(SubjectRequest request, Long id);
    void delete(Long id);
    Page<SubjectResponse> searchRequest(SubjectSearchRequest request, Pageable pageable);
    List<SubjectResponseAll> getSubjectByTeacher(Long teacherId);
}
