package com.studentmanagementsystem.service.schoolService.impl;

import com.studentmanagementsystem.exception.ResourceNotFoundException;
import com.studentmanagementsystem.model.schoolModel.Assessment;
import com.studentmanagementsystem.repository.schoolRepository.AssessmentRepository;
import com.studentmanagementsystem.service.schoolService.AssessmentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AssessmentServiceImpl implements AssessmentService {

    private final AssessmentRepository assessmentRepository;

    public AssessmentServiceImpl(AssessmentRepository assessmentRepository) {
        this.assessmentRepository = assessmentRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Assessment> listAS() {
        return assessmentRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Assessment> getAssessmentByGrade(String studentGrade) {
        return assessmentRepository.findByStudentGrade(studentGrade);
    }

    @Override
    @Transactional
    public Assessment addAS(Assessment assessment) {
        return assessmentRepository.save(assessment);
    }

    @Override
    @Transactional(readOnly = true)
    public Assessment findByAssessmentId(String assessmentId) {
        Assessment assessment = assessmentRepository.findByAssessmentId(assessmentId);
        if (assessment == null) {
            throw new ResourceNotFoundException("Assessment not found with id: " + assessmentId, null);
        }
        return assessment;
    }

    @Override
    @Transactional
    public void deleteByAssessmentId(String assessmentId) {
        if (assessmentRepository.findByAssessmentId(assessmentId) == null) {
            throw new ResourceNotFoundException("Assessment not found with id: " + assessmentId, null);
        }
        assessmentRepository.deleteByAssessmentId(assessmentId);
    }
}