package com.example.subject_service.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.example.subject_service.Model.Subject;

public interface SubjectRepository extends JpaRepository<Subject, Long>, JpaSpecificationExecutor<Subject> {
    boolean existsBySubjectName(String subjectName);

    boolean existsBySubjectNameAndIdNot(String subjectName, Long id);

    boolean existsBySubjectNameAndTeacherIdIsNotNull(String subjectName);

    boolean existsByTeacherIdAndSubjectNameAndIdNot(Long teacherId, String subjectName, Long id);

    List<Subject> findByTeacherId(Long teacherId);

}
