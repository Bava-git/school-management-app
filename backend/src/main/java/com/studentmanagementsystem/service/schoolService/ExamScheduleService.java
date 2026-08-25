package com.studentmanagementsystem.service.schoolService;

import com.studentmanagementsystem.model.schoolModel.Exam;

import java.util.List;

public interface ExamScheduleService {

    List<Exam> fullExamSchedule();

    List<Exam> getByGradeAndType(String examGrade, String examType);

    Exam addExam(Exam exam);

    void deleteExam(String examId);
}