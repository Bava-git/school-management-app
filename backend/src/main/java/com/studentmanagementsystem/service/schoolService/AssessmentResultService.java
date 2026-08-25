package com.studentmanagementsystem.service.schoolService;

import com.studentmanagementsystem.model.schoolModel.AssessmentResult;

import java.util.List;

public interface AssessmentResultService {

    List<AssessmentResult> listARS();

    AssessmentResult addARS(AssessmentResult assessmentResult);

    List<AssessmentResult> findByStudentID(String studentID);

    AssessmentResult updateARS(AssessmentResult assessmentResult);
}