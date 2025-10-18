package com.example.grade_service.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.grade_service.Model.Grade;

public interface GradeRepository extends JpaRepository<Grade, Long>{
    List<Grade> findByStudentIdAndSubjectId(Long studentId, Long subjectId);
}
