package com.example.student_service.Mapper;

import java.util.List;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.example.student_service.Dto.StudentRequest;
import com.example.student_service.Dto.StudentResponse;
import com.example.student_service.Dto.StudentResponseClass;
import com.example.student_service.Model.Student;

@Mapper(componentModel = "spring")
public interface StudentMapper {
    
    Student toEntity(StudentRequest request);

    StudentResponse toResponseAll(Student student);

    StudentResponseClass toResponse(Student student);

    List<Student> toList(List<Student> students);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateStudent(@MappingTarget Student student, StudentRequest request);
}
