package com.studentmanagementsystem.controller.schoolController;

import com.studentmanagementsystem.model.schoolModel.AssessmentResult;
import com.studentmanagementsystem.service.schoolService.AssessmentResultService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("studentreport/assessmentresult")
public class AssessmentResultController {

    private final AssessmentResultService assessmentResultService;

    public AssessmentResultController(AssessmentResultService assessmentResultService) {
        this.assessmentResultService = assessmentResultService;
    }

    @GetMapping
    public ResponseEntity<List<AssessmentResult>> listARS() {
        return ResponseEntity.ok(assessmentResultService.listARS());
    }

    @PostMapping("/add")
    public ResponseEntity<AssessmentResult> addARS(@RequestBody AssessmentResult assessmentResult) {
        return ResponseEntity.status(HttpStatus.CREATED).body(assessmentResultService.addARS(assessmentResult));
    }

    @GetMapping("/{studentID}")
    public ResponseEntity<List<AssessmentResult>> findByStudentID(@PathVariable String studentID) {
        return ResponseEntity.ok(assessmentResultService.findByStudentID(studentID));
    }

    @PutMapping
    public ResponseEntity<AssessmentResult> updateARS(@RequestBody AssessmentResult assessmentResult) {
        return ResponseEntity.ok(assessmentResultService.updateARS(assessmentResult));
    }
}