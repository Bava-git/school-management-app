package com.studentmanagementsystem.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "teacherdb")
public class Teacher {

    @Id
    @JsonProperty("teacher_id")
    @Column(name = "teacher_id")
    private long teacherId;

    @JsonProperty("teacher_name")
    @Column(name = "teacher_name")
    private String teacherName;

    @JsonProperty("teacher_dob")
    @Column(name = "teacher_dob")
    private String teacherDob;

    @JsonProperty("teacher_gender")
    @Column(name = "teacher_gender")
    private String teacherGender;

    @JsonProperty("teacher_street_name")
    @Column(name = "teacher_street_name")
    private String teacherStreetName;

    @JsonProperty("teacher_city")
    @Column(name = "teacher_city")
    private String teacherCity;

    @JsonProperty("teacher_marital_status")
    @Column(name = "teacher_marital_status")
    private String teacherMaritalStatus;

    @JsonProperty("teacher_phone_num")
    @Column(name = "teacher_phone_num")
    private long teacherPhoneNum;

    @JsonProperty("teacher_email")
    @Column(name = "teacher_email")
    private String teacherEmail;

    @JsonProperty("teacher_education")
    @Column(name = "teacher_education")
    private String teacherEducation;

    @JsonProperty("teacher_course")
    @Column(name = "teacher_course")
    private String teacherCourse;

    @JsonProperty("teacher_aadhar_num")
    @Column(name = "teacher_aadhar_num")
    private long teacherAadharNum;

    @JsonProperty("teacher_date_of_hire")
    @Column(name = "teacher_date_of_hire")
    private String teacherDateOfHire;

    @JsonProperty("teacher_previous_employment")
    @Column(name = "teacher_previous_employment")
    private String teacherPreviousEmployment;

    @JsonProperty("teacher_experience")
    @Column(name = "teacher_experience")
    private int teacherExperience;

    @JsonProperty("teacher_salary")
    @Column(name = "teacher_salary")
    private int teacherSalary;

    @JsonProperty("teacher_background_check")
    @Column(name = "teacher_background_check")
    private boolean teacherBackgroundCheck;

    @JsonProperty("teacher_subject")
    @Column(name = "teacher_subject")
    private String teacherSubject;
}
