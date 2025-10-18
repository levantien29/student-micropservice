package com.example.classroom_service.Mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.example.classroom_service.Dto.ClassRoomRequest;
import com.example.classroom_service.Dto.ClassRoomResponse;
import com.example.classroom_service.Dto.ClassRoomResponseSt;
import com.example.classroom_service.Dto.ClassRoomResponseTc;
import com.example.classroom_service.Model.ClassRoom;

@Mapper(componentModel = "spring")
public interface ClassRoomMapper {

    @Mapping(target = "id", ignore = true)
    ClassRoom toEntity(ClassRoomRequest request);

    ClassRoomResponse toResponse(ClassRoom classRoom);

    ClassRoomResponseSt toResponsest(ClassRoom classRoom);

    ClassRoomResponseTc toResponseTc(ClassRoom classRoom);

    @Mapping(target = "id", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy  = NullValuePropertyMappingStrategy.IGNORE)
    void update(@MappingTarget ClassRoom classRoom, ClassRoomRequest request);
}
