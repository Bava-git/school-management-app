package com.studentmanagementsystem.model.schoolModel;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "examscheduledb")
public class Exam {

    @Id
    private String examId;

    @JsonProperty("exam_subjectcode")
    @Column(name = "exam_subjectcode")
    private String examSubjectCode;

    @JsonProperty("exam_subjectname")
    @Column(name = "exam_subjectname")
    private String examSubjectName;

    @JsonProperty("exam_date")
    @Column(name = "exam_date")
    private Date examDate;

    @JsonProperty("exam_grade")
    @Column(name = "exam_grade")
    private String examGrade;

    @JsonProperty("exam_time")
    @Column(name = "exam_time")
    private String examTime;

    @JsonProperty("exam_type")
    @Column(name = "exam_type")
    private String examType;
}