package com.example.subject_service.Mapper;

import java.util.List;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.example.subject_service.Dto.SubjectRequest;
import com.example.subject_service.Dto.SubjectResponse;
import com.example.subject_service.Dto.SubjectResponseAll;
import com.example.subject_service.Model.Subject;

@Mapper(componentModel = "spring")
public interface SubjectMapper {
    @Mapping(target = "id", ignore = true)
    Subject toEntity(SubjectRequest request);

    SubjectResponse toResponse(Subject subject);

    SubjectResponseAll toResponseAll(Subject subject);

    List<SubjectResponse> toList(List<Subject> subjects);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    void update(@MappingTarget Subject subject, SubjectRequest request);

}
