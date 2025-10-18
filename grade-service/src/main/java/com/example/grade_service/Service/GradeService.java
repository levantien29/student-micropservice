package com.example.grade_service.Service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.grade_service.Dto.GradeRequest;
import com.example.grade_service.Dto.GradeResponse;
import com.example.grade_service.Dto.StudentResponse;
import com.example.grade_service.Dto.SubjectResponse;
import com.example.grade_service.Exception.BadRequestException;
import com.example.grade_service.Exception.ResourceNotFoundException;
import com.example.grade_service.Mapper.GradeMapper;
import com.example.grade_service.Model.Grade;
import com.example.grade_service.Repository.GradeRepository;
import com.example.grade_service.client.StudentClient;
import com.example.grade_service.client.SubjectClient;

import feign.Feign;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GradeService implements IGradeService {

    private final GradeRepository repository;
    private final GradeMapper mapper;
    private final StudentClient studentClient;
    private final SubjectClient subjectClient;

    @Override
    public Page<GradeResponse> getAll(Pageable pageable) {
        Page<Grade> grades = repository.findAll(pageable);

        return grades.map(grade -> {
            GradeResponse response = mapper.toResponse(grade);
            try {
                StudentResponse student = studentClient.getStudentById(grade.getStudentId());
                SubjectResponse subject = subjectClient.getSubjectById(grade.getSubjectId());
                response.setStudent(student);
                response.setSubject(subject);
            } catch (feign.FeignException e) {
                System.err.println("Không thể lấy thông tin student/subject cho grade id = " + grade.getId());
            }
            return response;
        });
    }

    @Override
    public GradeResponse getById(Long id) {
        Grade grade = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("id", "Không tìm thấy điểm có id: " + id));
        return mapper.toResponse(grade);
    }

    @Override
    public GradeResponse create(GradeRequest request) {
        StudentResponse student = null;
        SubjectResponse subject = null;
        try {
            student = studentClient.getStudentById(request.getStudentId());
        } catch (feign.FeignException.NotFound e) {
            // TODO: handle exception
            throw new ResourceNotFoundException("studentId",
                    "Không tìm thấy sinh viên có id : " + request.getStudentId());
        } catch (feign.FeignException e) {
            throw new BadRequestException("Không kết nối được với student-service", "studentId");
        }
        try {
            subject = subjectClient.getSubjectById(request.getSubjectId());
        } catch (feign.FeignException.NotFound e) {
            // TODO: handle exception
            throw new ResourceNotFoundException("Không tìm thấy môn học có id : " + request.getSubjectId(),
                    "subjectId");
        } catch (feign.FeignException e) {
            throw new BadRequestException("Không kết nối được với subject-service", "subjectId");
        }
        if (repository.findByStudentIdAndSubjectId(request.getStudentId(), request.getSubjectId()).isEmpty()) {
            throw new BadRequestException("Sinh viên đã có điểm cho môn học này", "score");
        }

        Grade grade = mapper.toEntity(request);
        Grade saved = repository.save(grade);

        GradeResponse response = mapper.toResponse(saved);
        response.setStudent(student);
        response.setSubject(subject);
        return response;
    }

    @Override
    public GradeResponse update(GradeRequest request, Long id) {
        Grade grade = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy điểm", "grade"));
        mapper.update(grade, request);

        StudentResponse student = null;
        SubjectResponse subject = null;
        try {
            subject = subjectClient.getSubjectById(request.getSubjectId());
            student = studentClient.getStudentById(request.getStudentId());
        } catch (feign.FeignException e) {
            // TODO: handle exception
        }
        Grade updated = repository.save(grade);

        GradeResponse response = mapper.toResponse(updated);
        response.setStudent(student);
        response.setSubject(subject);
        return response;
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("id", "Không tìm thấy điểm có id: " + id);
        }
        repository.deleteById(id);
    }
}
