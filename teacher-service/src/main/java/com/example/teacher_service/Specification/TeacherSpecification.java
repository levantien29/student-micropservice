package com.example.teacher_service.Specification;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import com.example.teacher_service.Dto.TeacherSearchRequest;
import com.example.teacher_service.Model.Teacher;

import jakarta.persistence.criteria.Predicate;

public class TeacherSpecification {

    public static Specification<Teacher> build(TeacherSearchRequest request) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (request.getName() != null && !request.getName().isBlank()) {
                predicates.add(cb.like(
                        cb.lower(root.get("name")),
                        "%" + request.getName().toLowerCase() + "%"));
            }

            if (request.getEmail() != null && !request.getEmail().isBlank()) {
                predicates.add(cb.like(
                        cb.lower(root.get("email")),
                        "%" + request.getEmail().toLowerCase() + "%"));
            }

            if (request.getPhone() != null && !request.getPhone().isBlank()) {
                predicates.add(cb.equal(root.get("phone"), request.getPhone()));
            }

            if (request.getDepartment() != null && !request.getDepartment().isBlank()) {
                predicates.add(cb.like(
                        cb.lower(root.get("department")),
                        "%" + request.getDepartment().toLowerCase() + "%"));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
