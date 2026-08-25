package com.studentmanagementsystem.controller.examsController;

import com.studentmanagementsystem.service.examsService.ExamHubService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("student")
public class ExamHubController {

    private final ExamHubService examHubService;

    public ExamHubController(ExamHubService examHubService) {
        this.examHubService = examHubService;
    }

    @GetMapping("/by-examName")
    public ResponseEntity<List<?>> getAllData(@RequestParam String examName) {
        return ResponseEntity.ok(examHubService.getAllData(examName));
    }

    @GetMapping("/by")
    public ResponseEntity<List<?>> getAllDataByGrade(@RequestParam String examName,
                                                     @RequestParam String studentGrade) {
        return ResponseEntity.ok(examHubService.getAllDataByGrade(examName, studentGrade));
    }
}