package com.studentmanagementsystem.repository.examsRepository;

import com.studentmanagementsystem.model.examsModel.HalfYearly;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HalfYearlyRepository extends JpaRepository<HalfYearly, Long> {

    List<HalfYearly> findByStudentId(String studentId);

    List<HalfYearly> findByStudentGrade(String studentGrade);
}