package com.studentmanagementsystem.controller.examsController;

import com.studentmanagementsystem.service.examsService.ExamFileService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@RestController
public class ExamUploadFile {

    private final ExamFileService examFileService;

    public ExamUploadFile(ExamFileService examFileService) {
        this.examFileService = examFileService;
    }

    @PostMapping("/student/marksheet/upload/{examName}/{studentGrade}")
    public ResponseEntity<String> uploadMarksheet(@RequestParam("file") MultipartFile file,
                                                  @PathVariable String examName,
                                                  @PathVariable String studentGrade) throws IOException {
        return ResponseEntity.ok(examFileService.uploadMarksheet(file, examName, studentGrade));
    }

    @GetMapping("/studentreport/{studentId}")
    public ResponseEntity<Map<String, Object>> getStudentReport(@PathVariable String studentId) {
        return ResponseEntity.ok(examFileService.getStudentReport(studentId));
    }
}