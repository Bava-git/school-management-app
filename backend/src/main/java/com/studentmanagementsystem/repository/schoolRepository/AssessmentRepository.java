package com.studentmanagementsystem.repository.schoolRepository;

import com.studentmanagementsystem.model.schoolModel.Assessment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AssessmentRepository extends JpaRepository<Assessment, Long> {

    void deleteByAssessmentId(String assessmentId);

    Assessment findByAssessmentId(String assessmentId);

    List<Assessment> findByStudentGrade(String studentGrade);
}