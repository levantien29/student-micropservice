package com.example.student_service.Specification;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import com.example.student_service.Dto.StudentSearch;
import com.example.student_service.Model.Student;

import jakarta.persistence.criteria.Predicate;

public class StudentSpecification {
    public static Specification<Student> build(StudentSearch request){
        return(root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            if (request.getName() != null && !request.getName().isBlank()) {
                predicates.add(cb.like(cb.lower(root.get("name")), "%" + request.getName().toLowerCase() + "%"));
            }
            if (request.getEmail() != null && !request.getEmail().isBlank()) {
                predicates.add(cb.like(cb.lower(root.get("email")), "%" + request.getEmail().toLowerCase() + "%"));
            }
            if (request.getAddress() != null && !request.getAddress().isBlank()) {
                predicates.add(cb.like(cb.lower(root.get("address")), "%" + request.getAddress().toLowerCase() + "%"));
            }
            if (request.getStudentCode() != null && !request.getStudentCode().isBlank()) {
                predicates.add(cb.like(cb.lower(root.get("studentcode")), "%" + request.getStudentCode().toLowerCase() + "%"));
            }
            if (request.getPhone() != null) {
                predicates.add(cb.equal(root.get("phone"), request.getPhone()));
            }
            if (request.getGender() != null && !request.getGender().isBlank()) {
                predicates.add(cb.like(cb.lower(root.get("gender")), "%" + request.getGender().toLowerCase() + "%"));
            }
            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
