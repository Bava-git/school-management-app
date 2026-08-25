package com.studentmanagementsystem.service.schoolService;

import com.studentmanagementsystem.model.schoolModel.Medical;

import java.util.List;

public interface MedicalService {

    List<Medical> getAllMS();

    List<Medical> findByStudentID(String studentID);

    Medical addMedicalDetails(Medical medical);
}