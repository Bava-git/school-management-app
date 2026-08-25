package com.studentmanagementsystem.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "studentpersonal")
public class Student {

    @Id
    @JsonProperty("student_id")
    @Column(name = "student_id")
    private String studentId;

    @JsonProperty("student_level")
    private String studentLevel;

    @JsonProperty("student_name")
    @Column(name = "student_name")
    private String studentName;

    @JsonProperty("student_fathername")
    @Column(name = "student_fathername")
    private String studentFatherName;

    @JsonProperty("student_mothername")
    @Column(name = "student_mothername")
    private String studentMotherName;

    @JsonProperty("student_parentphone")
    @Column(name = "student_parentphone")
    private long studentParentPhone;

    @JsonProperty("student_parentemail")
    @Column(name = "student_parentemail")
    private String studentParentEmail;

    @JsonProperty("student_emergencycontact")
    @Column(name = "student_emergencycontact")
    private long studentEmergencyContact;

    @JsonProperty("student_streetname")
    @Column(name = "student_streetname")
    private String studentStreetName;

    @JsonProperty("student_city")
    @Column(name = "student_city")
    private String studentCity;

    @JsonProperty("student_zipcode")
    @Column(name = "student_zipcode")
    private int studentZipcode;

    @JsonProperty("student_bloodgroup")
    @Column(name = "student_bloodgroup")
    private String studentBloodGroup;

    @JsonProperty("student_dob")
    @Column(name = "student_dob")
    private Date studentDob;
}
