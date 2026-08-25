package com.studentmanagementsystem.service.schoolService.impl;

import com.studentmanagementsystem.exception.ResourceAlreadyExistException;
import com.studentmanagementsystem.exception.ResourceNotFoundException;
import com.studentmanagementsystem.model.schoolModel.Exam;
import com.studentmanagementsystem.repository.schoolRepository.ExamScheduleRepository;
import com.studentmanagementsystem.service.schoolService.ExamScheduleService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ExamScheduleServiceImpl implements ExamScheduleService {

    private final ExamScheduleRepository examScheduleRepository;

    public ExamScheduleServiceImpl(ExamScheduleRepository examScheduleRepository) {
        this.examScheduleRepository = examScheduleRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Exam> fullExamSchedule() {
        return examScheduleRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Exam> getByGradeAndType(String examGrade, String examType) {
        return examScheduleRepository.findByExamGradeAndExamType(examGrade, examType);
    }

    @Override
    @Transactional
    public Exam addExam(Exam exam) {
        List<Exam> allExam = examScheduleRepository.findByExamGradeAndExamType(exam.getExamGrade(), exam.getExamType());
        boolean isUnique = allExam.stream()
                .noneMatch(item -> item.getExamSubjectName().equals(exam.getExamSubjectName()));
        if (isUnique) {
            return examScheduleRepository.save(exam);
        }
        throw new ResourceAlreadyExistException(
                "Exam schedule already exists for subject: " + exam.getExamSubjectName(), null);
    }

    @Override
    @Transactional
    public void deleteExam(String examId) {
        if (!examScheduleRepository.existsById(examId)) {
            throw new ResourceNotFoundException("Exam schedule not found with id: " + examId, null);
        }
        examScheduleRepository.deleteByExamId(examId);
    }
}