package com.example.student_service.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.student_service.Client.ClassRoomClient;
import com.example.student_service.Dto.ClassRoomResponse;
import com.example.student_service.Dto.StudentRequest;
import com.example.student_service.Dto.StudentResponse;
import com.example.student_service.Dto.StudentResponseClass;
import com.example.student_service.Dto.StudentSearch;
import com.example.student_service.Exception.BadRequestException;
import com.example.student_service.Exception.ResourceNotFoundException;
import com.example.student_service.Mapper.StudentMapper;
import com.example.student_service.Model.Student;
import com.example.student_service.Repository.StudentRepository;
import com.example.student_service.Specification.StudentSpecification;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StudentService implements IStudentService {
    private final StudentRepository repository;
    private final StudentMapper mapper;
    private final ClassRoomClient classRoomClient;

    @Override
    public Page<StudentResponse> getAll(Pageable pageable) {
        return repository.findAll(pageable).map(mapper::toResponseAll);
    }

    @Override
    public StudentResponseClass getById(Long id) {
        Student student = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sinh viên có id : " + id, "id"));
        StudentResponseClass response = mapper.toResponse(student);

        if (student.getClassroomId() != null) {
            ClassRoomResponse classroom = classRoomClient.getClassRoomById(student.getClassroomId());
            response.setClassroom(classroom);
        }
        return response;
    }

    @Override
    public StudentResponseClass createStudent(StudentRequest request) {
        if (repository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email đã tồn tại.", "email");
        }
        if (repository.existsByStudentCode(request.getStudentCode())) {
            throw new BadRequestException("Mã sinh viên đã tồn tại.", "studentCode");
        }
        ClassRoomResponse classroom = null;
        if (request.getClassroomId() != null) {
            try {
                classroom = classRoomClient.getClassRoomById(request.getClassroomId());
            } catch (feign.FeignException.NotFound e) {
                throw new ResourceNotFoundException(
                        "Không tìm thấy lớp học có id: " + request.getClassroomId(),
                        "classroomId");
            } catch (feign.FeignException e) {
                throw new BadRequestException(
                        "Không thể kết nối tới Classroom Service: " + e.getMessage(),
                        "classroomId");
            }
        }
        Student student = mapper.toEntity(request);
        Student savedStudent = repository.save(student);
        StudentResponseClass response = mapper.toResponse(savedStudent);
        response.setClassroom(classroom);
        return response;
    }

    @Override
    public StudentResponseClass updateStudent(StudentRequest request, Long id) {
        Student student = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sinh viên có id : " + id, "id"));
        if (repository.existsByEmailAndIdNot(request.getEmail(), id)) {
            throw new BadRequestException("Email đã tồn tại, vui lòng nhập email khác..", "email");
        }
        if (repository.existsByStudentCodeAndIdNot(request.getStudentCode(), id)) {
            throw new BadRequestException("Mã sinh viên đã tồn tại, vui lòng nhập mã sinh viên khác..", "studentCode");
        }
        mapper.updateStudent(student, request);
        return mapper.toResponse(student);
    }

    @Override
    public void deleteStudent(Long id) {
        Student student = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sinh viên có id : " + id, "id"));
        repository.delete(student);
    }

    @Override
    public Page<StudentResponse> searchStudent(StudentSearch search, Pageable pageable) {
        Page<Student> page = repository.findAll(StudentSpecification.build(search), pageable);
        return page.map(mapper::toResponseAll);
    }

    @Override
    public List<StudentResponse> getStudentsByClassroom(Long classroomId) {
        List<Student> students = repository.findByClassroomId(classroomId);
        
        return students.stream()
                .map(mapper::toResponseAll)
                .collect(Collectors.toList());
    }
}
