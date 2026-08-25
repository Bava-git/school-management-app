package com.studentmanagementsystem.repository.examsRepository;

import com.studentmanagementsystem.model.examsModel.Quarterly;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuarterlyRepository extends JpaRepository<Quarterly, Long> {

    List<Quarterly> findByStudentId(String studentId);

    List<Quarterly> findByStudentGrade(String studentGrade);
}