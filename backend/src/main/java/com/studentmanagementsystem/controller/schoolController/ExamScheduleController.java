package com.studentmanagementsystem.controller.schoolController;

import com.studentmanagementsystem.model.schoolModel.Exam;
import com.studentmanagementsystem.service.schoolService.ExamScheduleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("school/examschedule")
public class ExamScheduleController {

    private final ExamScheduleService examScheduleService;

    public ExamScheduleController(ExamScheduleService examScheduleService) {
        this.examScheduleService = examScheduleService;
    }

    @GetMapping
    public ResponseEntity<List<Exam>> fullExamSchedule() {
        return ResponseEntity.ok(examScheduleService.fullExamSchedule());
    }

    @GetMapping("/by")
    public ResponseEntity<List<Exam>> getByGradeAndType(@RequestParam String examGrade,
                                                        @RequestParam String examType) {
        return ResponseEntity.ok(examScheduleService.getByGradeAndType(examGrade, examType));
    }

    @PostMapping("/add")
    public ResponseEntity<Exam> addExam(@RequestBody Exam exam) {
        return ResponseEntity.status(HttpStatus.CREATED).body(examScheduleService.addExam(exam));
    }

    @DeleteMapping("/delete/{examId}")
    public ResponseEntity<Void> deleteExam(@PathVariable String examId) {
        examScheduleService.deleteExam(examId);
        return ResponseEntity.noContent().build();
    }
}