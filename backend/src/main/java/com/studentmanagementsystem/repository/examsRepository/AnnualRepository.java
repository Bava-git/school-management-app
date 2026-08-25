package com.studentmanagementsystem.repository.examsRepository;

import com.studentmanagementsystem.model.examsModel.Annual;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AnnualRepository extends JpaRepository<Annual, Long> {

    List<Annual> findByStudentId(String studentId);

    List<Annual> findByStudentGrade(String studentGrade);
}