package com.example.teacher_service.Service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.teacher_service.Client.SubjectClient;
import com.example.teacher_service.Dto.SubjectResponse;
import com.example.teacher_service.Dto.TeacherRequest;
import com.example.teacher_service.Dto.TeacherResponse;
import com.example.teacher_service.Dto.TeacherResponseSj;
import com.example.teacher_service.Dto.TeacherSearchRequest;
import com.example.teacher_service.Exception.BadRequestException;
import com.example.teacher_service.Exception.ResourceNotFoundException;
import com.example.teacher_service.Mapper.TeacherMapper;
import com.example.teacher_service.Model.Teacher;
import com.example.teacher_service.Repository.TeacherRepository;
import com.example.teacher_service.Specification.TeacherSpecification;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TeacherService implements ITeacherService {

    private final TeacherRepository repository;
    private final TeacherMapper mapper;
    private final SubjectClient subjectClient;

    @Override
    public Page<TeacherResponse> getAll(Pageable pageable) {
        Page<Teacher> teachers = repository.findAll(pageable);
        return teachers.map(mapper::toResponse);
    }

    @Override
    public TeacherResponseSj getById(Long id) {
        Teacher teacher = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("id", "Không tìm thấy giáo viên có id: " + id));
        TeacherResponseSj responseSj = mapper.toResponseSj(teacher);
        try {
            List<SubjectResponse> subject = subjectClient.getSubjectByTeacher(id);
            responseSj.setSubject(subject);
        } catch (Exception e) {
            // TODO: handle exception
            System.err.println("Lỗi khi gọi subject-service: " + e.getMessage());
            responseSj.setSubject(List.of());
        }
        return responseSj;
    }

    @Override
    public TeacherResponse create(TeacherRequest request) {
        if (repository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email đã tồn tại: " + request.getEmail(), "email");
        }

        Teacher teacher = mapper.toEntity(request);
        return mapper.toResponse(repository.save(teacher));
    }

    @Override
    public TeacherResponse update(TeacherRequest request, Long id) {
        Teacher teacher = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("id", "Không tìm thấy giáo viên có id: " + id));

        if (repository.existsByEmailAndIdNot(request.getEmail(), id)) {
            throw new BadRequestException("Email đã tồn tại ở giáo viên khác: " + request.getEmail(), "email");
        }

        mapper.update(teacher, request);
        return mapper.toResponse(repository.save(teacher));
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("id", "Không tìm thấy giáo viên có id: " + id);
        }
        repository.deleteById(id);
    }

    @Override
    public Page<TeacherResponse> searchRequest(TeacherSearchRequest request, Pageable pageable) {
        Page<Teacher> teachers = repository.findAll(TeacherSpecification.build(request), pageable);
        return teachers.map(mapper::toResponse);
    }
}
