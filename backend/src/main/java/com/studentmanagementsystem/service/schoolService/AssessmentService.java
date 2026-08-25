package com.studentmanagementsystem.service.schoolService;

import com.studentmanagementsystem.model.schoolModel.Assessment;

import java.util.List;

public interface AssessmentService {

    List<Assessment> listAS();

    List<Assessment> getAssessmentByGrade(String studentGrade);

    Assessment addAS(Assessment assessment);

    Assessment findByAssessmentId(String assessmentId);

    void deleteByAssessmentId(String assessmentId);
}