package com.example.subject_service.Specification;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import com.example.subject_service.Dto.SubjectSearchRequest;
import com.example.subject_service.Model.Subject;

import jakarta.persistence.criteria.Predicate;

public class SubjectSpecification {

    public static Specification<Subject> build(SubjectSearchRequest request) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (request.getSubjectName() != null && !request.getSubjectName().isBlank()) {
                predicates.add(cb.like(
                        cb.lower(root.get("subjectName")),
                        "%" + request.getSubjectName().toLowerCase() + "%"));
            }

            if (request.getCredit() != null) {
                predicates.add(cb.equal(root.get("credit"), request.getCredit()));
            }
            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
