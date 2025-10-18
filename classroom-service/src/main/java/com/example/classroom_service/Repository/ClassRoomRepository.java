package com.example.classroom_service.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.example.classroom_service.Model.ClassRoom;

public interface ClassRoomRepository extends JpaRepository<ClassRoom, Long>, JpaSpecificationExecutor<ClassRoom> {
    boolean existsByClassName(String className);

    boolean existsByClassNameAndIdNot(String className, Long id);
}
