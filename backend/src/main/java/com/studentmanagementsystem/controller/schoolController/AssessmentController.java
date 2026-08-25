package com.studentmanagementsystem.controller.schoolController;

import com.studentmanagementsystem.model.schoolModel.Assessment;
import com.studentmanagementsystem.service.schoolService.AssessmentService;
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
@RequestMapping("studentreport/assessment")
public class AssessmentController {

    private final AssessmentService assessmentService;

    public AssessmentController(AssessmentService assessmentService) {
        this.assessmentService = assessmentService;
    }

    @GetMapping
    public ResponseEntity<List<Assessment>> listAS() {
        return ResponseEntity.ok(assessmentService.listAS());
    }

    @GetMapping("/by")
    public ResponseEntity<List<Assessment>> getAssessmentByGrade(@RequestParam String studentGrade) {
        return ResponseEntity.ok(assessmentService.getAssessmentByGrade(studentGrade));
    }

    @PostMapping("/add")
    public ResponseEntity<Assessment> addAS(@RequestBody Assessment assessment) {
        return ResponseEntity.status(HttpStatus.CREATED).body(assessmentService.addAS(assessment));
    }

    @GetMapping("/{assessmentId}")
    public ResponseEntity<Assessment> findByAssessmentId(@PathVariable String assessmentId) {
        return ResponseEntity.ok(assessmentService.findByAssessmentId(assessmentId));
    }

    @DeleteMapping("/delete/{assessmentId}")
    public ResponseEntity<Void> deleteByAssessmentId(@PathVariable String assessmentId) {
        assessmentService.deleteByAssessmentId(assessmentId);
        return ResponseEntity.noContent().build();
    }
}