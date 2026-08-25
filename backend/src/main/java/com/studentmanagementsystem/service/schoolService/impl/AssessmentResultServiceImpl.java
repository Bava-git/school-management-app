package com.studentmanagementsystem.service.schoolService.impl;

import com.studentmanagementsystem.exception.ResourceNotFoundException;
import com.studentmanagementsystem.model.schoolModel.AssessmentResult;
import com.studentmanagementsystem.repository.schoolRepository.AssessmentResultRepository;
import com.studentmanagementsystem.service.schoolService.AssessmentResultService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AssessmentResultServiceImpl implements AssessmentResultService {

    private final AssessmentResultRepository assessResRep;

    public AssessmentResultServiceImpl(AssessmentResultRepository assessResRep) {
        this.assessResRep = assessResRep;
    }

    @Override
    @Transactional(readOnly = true)
    public List<AssessmentResult> listARS() {
        return assessResRep.findAll();
    }

    @Override
    @Transactional
    public AssessmentResult addARS(AssessmentResult assessmentResult) {
        return assessResRep.save(assessmentResult);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AssessmentResult> findByStudentID(String studentID) {
        return assessResRep.findByStudentId(studentID);
    }

    @Override
    @Transactional
    public AssessmentResult updateARS(AssessmentResult updateAssessmentResult) {
        AssessmentResult existing = assessResRep.findByStudentIdAndAssessmentId(
                        updateAssessmentResult.getStudentId(), updateAssessmentResult.getAssessmentId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Assessment not found for student: " + updateAssessmentResult.getStudentId(), null));
        existing.setAssessmentMark(updateAssessmentResult.getAssessmentMark());
        return assessResRep.save(existing);
    }
}