package com.studentmanagementsystem.model.schoolModel;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.studentmanagementsystem.model.Student;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "medicaldb")
public class Medical {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @JsonProperty("student_id")
    @Column(name = "student_id", insertable = false, updatable = false)
    private String studentId;

    @ManyToOne
    @JoinColumn(name = "student_id", referencedColumnName = "student_id")
    private Student student;

    @JsonProperty("Medical_Issue1")
    @Column(name = "Medical_Issue1")
    private String medicalIssue1;

    @JsonProperty("Medical_Issue2")
    @Column(name = "Medical_Issue2")
    private String medicalIssue2;

    @JsonProperty("Medical_Issue3")
    @Column(name = "Medical_Issue3")
    private String medicalIssue3;

    @JsonProperty("Medical_Symptom1")
    @Column(name = "Medical_Symptom1")
    private String medicalSymptom1;

    @JsonProperty("Medical_Symptom2")
    @Column(name = "Medical_Symptom2")
    private String medicalSymptom2;

    @JsonProperty("Medical_Symptom3")
    @Column(name = "Medical_Symptom3")
    private String medicalSymptom3;

    @JsonProperty("Medical_Medicine1")
    @Column(name = "Medical_Medicine1")
    private String medicalMedicine1;

    @JsonProperty("Medical_Medicine2")
    @Column(name = "Medical_Medicine2")
    private String medicalMedicine2;

    @JsonProperty("Medical_Medicine3")
    @Column(name = "Medical_Medicine3")
    private String medicalMedicine3;
}