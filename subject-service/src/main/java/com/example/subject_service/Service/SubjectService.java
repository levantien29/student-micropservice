package com.example.subject_service.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.subject_service.Client.TeacherClient;
import com.example.subject_service.Dto.SubjectRequest;
import com.example.subject_service.Dto.SubjectResponse;
import com.example.subject_service.Dto.SubjectResponseAll;
import com.example.subject_service.Dto.SubjectSearchRequest;
import com.example.subject_service.Dto.TeacherResponse;
import com.example.subject_service.Exception.BadRequestException;
import com.example.subject_service.Exception.ResourceNotFoundException;
import com.example.subject_service.Mapper.SubjectMapper;
import com.example.subject_service.Model.Subject;
import com.example.subject_service.Repository.SubjectRepository;
import com.example.subject_service.Specification.SubjectSpecification;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SubjectService implements ISubjectService {

    private final SubjectRepository repository;
    private final SubjectMapper mapper;
    private final TeacherClient teacherClient;

    @Override
    public Page<SubjectResponseAll> getAll(Pageable pageable) {
        Page<Subject> subjects = repository.findAll(pageable);
        return subjects.map(mapper::toResponseAll);
    }

    @Override
    public SubjectResponse getById(Long id) {
        Subject subject = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("id", "Không tìm thấy môn học có id: " + id));
        SubjectResponse response = mapper.toResponse(subject);
        if (subject.getTeacherId() != null) {
            TeacherResponse teacher = teacherClient.getTeacherById(subject.getTeacherId());
            response.setTeacher(teacher);
        }
        return response;
    }

    @Override
    public SubjectResponse create(SubjectRequest request) {
        if (repository.existsBySubjectName(request.getSubjectName())) {
            throw new BadRequestException("Tên môn học đã tồn tại: " + request.getSubjectName(), "subjectName");
        }
        if (repository.existsBySubjectNameAndTeacherIdIsNotNull(request.getSubjectName())) {
            throw new BadRequestException("Môn học đã có giáo viên dạy, vui lòng kiểm tra lại..", "subjectName");
        }
        TeacherResponse teacher = null;
        try {
            teacher = teacherClient.getTeacherById(request.getTeacherId());
        } catch (feign.FeignException.NotFound e) {
            // TODO: handle exception
            throw new ResourceNotFoundException("Không tìm thấy giáo viên có id : " + request.getTeacherId(), "teacherId");
        } catch (feign.FeignException e){
            throw new BadRequestException("Không kết nối được với teacher-service", "teacherId");
        }
        Subject subject = mapper.toEntity(request);
        Subject saved = repository.save(subject);
        SubjectResponse response = mapper.toResponse(saved);
        response.setTeacher(teacher);
        return response;
    }

    @Override
    public SubjectResponse update(SubjectRequest request, Long id) {
        Subject subject = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("id", "Không tìm thấy môn học có id: " + id));

        if (repository.existsBySubjectNameAndIdNot(request.getSubjectName(), id)) {
            throw new BadRequestException("Tên môn học đã tồn tại: " + request.getSubjectName(), "subjectName");
        }
        TeacherResponse teacher = null;
        try {
            teacher = teacherClient.getTeacherById(request.getTeacherId());
        } catch (feign.FeignException.NotFound e) {
            // TODO: handle exception
            throw new ResourceNotFoundException("Không tìm thấy giáo viên có id : " + request.getTeacherId(), "teacherId");
        } catch (feign.FeignException e){
            throw new BadRequestException("Không kết nối được với teacher-service", "teacherId");
        }
        mapper.update(subject, request);
        Subject saved = repository.save(subject);
        SubjectResponse response = mapper.toResponse(saved);
        response.setTeacher(teacher);
        return response;
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("id", "Không tìm thấy môn học có id: " + id);
        }
        repository.deleteById(id);
    }

    @Override
    public Page<SubjectResponse> searchRequest(SubjectSearchRequest request, Pageable pageable) {
        Page<Subject> subjects = repository.findAll(SubjectSpecification.build(request), pageable);
        return subjects.map(mapper::toResponse);
    }

    @Override
    public List<SubjectResponseAll> getSubjectByTeacher(Long teacherId){
        List<Subject> subjects = repository.findByTeacherId(teacherId);

        return subjects.stream()
        .map(mapper::toResponseAll)
        .collect(Collectors.toList());
    }
}
