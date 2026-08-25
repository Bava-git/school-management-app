package com.studentmanagementsystem.controller.schoolController;

import com.studentmanagementsystem.model.schoolModel.Medical;
import com.studentmanagementsystem.service.schoolService.MedicalService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("student/medical")
public class MedicalController {

    private final MedicalService medicalService;

    public MedicalController(MedicalService medicalService) {
        this.medicalService = medicalService;
    }

    @GetMapping
    public ResponseEntity<List<Medical>> getAllMS() {
        return ResponseEntity.ok(medicalService.getAllMS());
    }

    @GetMapping("/{studentID}")
    public ResponseEntity<List<Medical>> findByStudentID(@PathVariable String studentID) {
        return ResponseEntity.ok(medicalService.findByStudentID(studentID));
    }

    @PostMapping("/add")
    public ResponseEntity<Medical> addMedicalDetails(@RequestBody Medical medical) {
        return ResponseEntity.status(HttpStatus.CREATED).body(medicalService.addMedicalDetails(medical));
    }
}