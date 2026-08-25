package com.studentmanagementsystem.service.examsService;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

public interface ExamFileService {

    String uploadMarksheet(MultipartFile file, String examName, String studentGrade) throws IOException;

    Map<String, Object> getStudentReport(String studentId);
}