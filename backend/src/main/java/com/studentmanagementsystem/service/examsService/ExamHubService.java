package com.studentmanagementsystem.service.examsService;

import java.util.List;

public interface ExamHubService {

    List<?> getAllData(String examName);

    List<?> getAllDataByGrade(String examName, String studentGrade);
}