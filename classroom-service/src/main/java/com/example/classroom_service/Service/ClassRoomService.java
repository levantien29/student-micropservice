package com.example.classroom_service.Service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.classroom_service.Client.StudentClient;
import com.example.classroom_service.Client.TeacherClient;
import com.example.classroom_service.Dto.ClassRoomRequest;
import com.example.classroom_service.Dto.ClassRoomResponse;
import com.example.classroom_service.Dto.ClassRoomResponseSt;
import com.example.classroom_service.Dto.ClassRoomResponseTc;
import com.example.classroom_service.Dto.ClassRoomSearch;
import com.example.classroom_service.Dto.StudentResponse;
import com.example.classroom_service.Dto.TeacherResponse;
import com.example.classroom_service.Exception.BadRequestException;
import com.example.classroom_service.Exception.ResourceNotFoundException;
import com.example.classroom_service.Mapper.ClassRoomMapper;
import com.example.classroom_service.Model.ClassRoom;
import com.example.classroom_service.Repository.ClassRoomRepository;
import com.example.classroom_service.Specification.ClassRoomSpecification;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ClassRoomService implements IClassRoomService {
    private final ClassRoomRepository repository;
    private final ClassRoomMapper mapper;
    private final StudentClient studentClient;
    private final TeacherClient teacherClient;

    @Override
    public Page<ClassRoomResponse> getAll(Pageable pageable) {
        return repository.findAll(pageable).map(mapper::toResponse);
    }

    @Override
    public ClassRoomResponseSt getById(Long id) {
        ClassRoom classRoom = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("id", "Không tìm thấy lớp học có id: " + id));
        ClassRoomResponseSt response = mapper.toResponsest(classRoom);
        try {
            List<StudentResponse> students = studentClient.getStudentByClassroom(id);
            response.setStudents(students);
        } catch (Exception e) {
            System.err.println("Lỗi khi gọi student-service: " + e.getMessage());
            response.setStudents(List.of());
        }
        if (classRoom.getTeacherId() != null) {
            try {
                TeacherResponse teacher = teacherClient.getTeacherById(classRoom.getTeacherId());
                response.setTeacher(teacher);
            } catch (Exception e) {
                System.err.println("Lỗi khi gọi teacher-service: " + e.getMessage());
                response.setTeacher(null);
            }
        }
        return response;
    }

    @Override
    public ClassRoomResponseTc create(ClassRoomRequest request) {
        if (repository.existsByClassName(request.getClassName())) {
            throw new BadRequestException("Tên lớp học đã tồn tại", "className");
        }
        TeacherResponse teacher = null;
        if (request.getTeacherId() != null) {
            try {
                teacher = teacherClient.getTeacherById(request.getTeacherId());
            } catch (feign.FeignException.NotFound e) {
                throw new ResourceNotFoundException(
                        "Không tìm thấy giáo viên có id : " + request.getTeacherId(), "id");
            } catch (feign.FeignException e) {
                throw new BadRequestException("Không thể kết nối tới teacher-servie :" + e.getMessage(), "teacherId");
            }
        }
        ClassRoom classRoom = mapper.toEntity(request);
        ClassRoom saverClass = repository.save(classRoom);
        ClassRoomResponseTc response = mapper.toResponseTc(saverClass);
        response.setTeacher(teacher);
        return response;
    }

    @Override
    public ClassRoomResponseTc update(ClassRoomRequest request, Long id) {
        ClassRoom classRoom = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("id", "Không tìm thấy lớp học có id: " + id));

        if (repository.existsByClassNameAndIdNot(request.getClassName(), id)) {
            throw new BadRequestException("Tên lớp học đã tồn tại", "className");
        }
        TeacherResponse teacher = null;
        if (request.getTeacherId() != null) {
            try {
                teacher = teacherClient.getTeacherById(request.getTeacherId());
            } catch (feign.FeignException.NotFound e) {
                throw new ResourceNotFoundException(
                        "Không tìm thấy giáo viên có id : " + request.getTeacherId(), "id");
            } catch (feign.FeignException e) {
                throw new BadRequestException("Không thể kết nối tới teacher-service: " + e.getMessage(), "teacherId");
            }
        }
        mapper.update(classRoom, request);
        ClassRoom saved = repository.save(classRoom);
        ClassRoomResponseTc response = mapper.toResponseTc(saved);
        response.setTeacher(teacher);
        return response;
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("id", "Không tìm thấy lớp học cần xóa");
        }
        repository.deleteById(id);
    }

    @Override
    public Page<ClassRoomResponse> search(ClassRoomSearch request, Pageable pageable) {
        Page<ClassRoom> page = repository.findAll(ClassRoomSpecification.build(request), pageable);
        return page.map(mapper::toResponse);
    }
}
