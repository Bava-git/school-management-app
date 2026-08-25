package com.studentmanagementsystem.repository.examsRepository;

import com.studentmanagementsystem.model.examsModel.MidtermOne;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MidtermOneRepository extends JpaRepository<MidtermOne, Long> {

    List<MidtermOne> findByStudentId(String studentId);

    List<MidtermOne> findByStudentGrade(String studentGrade);
}
