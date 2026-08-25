package com.studentmanagementsystem.service.schoolService.impl;

import com.studentmanagementsystem.model.schoolModel.Medical;
import com.studentmanagementsystem.repository.schoolRepository.MedicalRepository;
import com.studentmanagementsystem.service.schoolService.MedicalService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MedicalServiceImpl implements MedicalService {

    private final MedicalRepository medicalRepository;

    public MedicalServiceImpl(MedicalRepository medicalRepository) {
        this.medicalRepository = medicalRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Medical> getAllMS() {
        return medicalRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Medical> findByStudentID(String studentID) {
        return medicalRepository.findByStudentId(studentID);
    }

    @Override
    @Transactional
    public Medical addMedicalDetails(Medical medical) {
        return medicalRepository.save(medical);
    }
}