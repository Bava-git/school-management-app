package com.studentmanagementsystem.dto;

import lombok.Data;

@Data
public class ExamHubDTO {

    private String tamil;
    private String english;
    private String maths;
    private String science;
    private String socialscience;

    private String studentId;
    private String studentGrade;

    private String assessmentId;
    private Double assessmentMark;

    private long teacherId;
}
