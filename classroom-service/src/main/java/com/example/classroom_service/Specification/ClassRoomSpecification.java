package com.example.classroom_service.Specification;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import com.example.classroom_service.Dto.ClassRoomSearch;
import com.example.classroom_service.Model.ClassRoom;

import jakarta.persistence.criteria.Predicate;

public class ClassRoomSpecification {
    public static Specification<ClassRoom> build(ClassRoomSearch request) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            if (request.getClassName() != null && !request.getClassName().isBlank()) {
                predicates.add(cb.like(cb.lower(root.get("className")), "%" + request.getClassName().toLowerCase() + "%"));
            }
            if (request.getDepartment() != null && !request.getDepartment().isBlank()) {
                predicates.add(cb.like(cb.lower(root.get("department")), "%" + request.getDepartment().toLowerCase() + "%"));
            }
            return cb.and(predicates.toArray(new Predicate[0]));
      };
    }
}