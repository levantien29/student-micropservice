package com.example.teacher_service.Mapper;

import java.util.List;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.example.teacher_service.Dto.TeacherRequest;
import com.example.teacher_service.Dto.TeacherResponse;
import com.example.teacher_service.Dto.TeacherResponseSj;
import com.example.teacher_service.Model.Teacher;

@Mapper(componentModel = "spring")
public interface TeacherMapper {
    @Mapping(target = "id", ignore = true)
    Teacher toEntity(TeacherRequest request);

    TeacherResponse toResponse(Teacher teacher);

    TeacherResponseSj toResponseSj(Teacher teacher);

    List<TeacherResponse> toList(List<Teacher> teachers);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    void update(@MappingTarget Teacher teacher, TeacherRequest request);

}
