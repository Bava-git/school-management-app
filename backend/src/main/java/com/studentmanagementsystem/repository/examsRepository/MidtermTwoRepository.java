package com.studentmanagementsystem.repository.examsRepository;

import com.studentmanagementsystem.model.examsModel.MidtermTwo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MidtermTwoRepository extends JpaRepository<MidtermTwo, Long> {

    List<MidtermTwo> findByStudentId(String studentId);

    List<MidtermTwo> findByStudentGrade(String studentGrade);
}
