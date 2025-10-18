package com.example.classroom_service.Service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.example.classroom_service.Dto.ClassRoomRequest;
import com.example.classroom_service.Dto.ClassRoomResponse;
import com.example.classroom_service.Dto.ClassRoomResponseSt;
import com.example.classroom_service.Dto.ClassRoomResponseTc;
import com.example.classroom_service.Dto.ClassRoomSearch;

public interface IClassRoomService {
    Page<ClassRoomResponse> getAll(Pageable pageable);
    ClassRoomResponseSt getById(Long id);
    ClassRoomResponseTc create(ClassRoomRequest request);
    ClassRoomResponseTc update(ClassRoomRequest request, Long id);
    void delete(Long id);
    Page<ClassRoomResponse> search(ClassRoomSearch request, Pageable pageable);
}

