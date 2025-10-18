package com.example.grade_service.Mapper;

import java.util.List;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.example.grade_service.Dto.GradeRequest;
import com.example.grade_service.Dto.GradeResponse;
import com.example.grade_service.Model.Grade;

@Mapper(componentModel = "spring")
public interface GradeMapper {
    // @Mapping(target = "id", ignore = true)
    GradeResponse toResponse(Grade grade);

    List<GradeResponse> tolist(List<Grade> grades);

    @Mapping(target = "id", ignore = true)
    Grade toEntity(GradeRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    void update(@MappingTarget Grade grade, GradeRequest request);

}
