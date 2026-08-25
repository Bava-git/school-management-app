package com.studentmanagementsystem.repository.examsRepository;

import com.studentmanagementsystem.model.examsModel.MidtermThree;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MidtermThreeRepository extends JpaRepository<MidtermThree, Long> {

    List<MidtermThree> findByStudentId(String studentId);

    List<MidtermThree> findByStudentGrade(String studentGrade);
}
