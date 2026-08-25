package com.studentmanagementsystem.service;

import com.studentmanagementsystem.model.Student;

import java.util.List;

public interface StudentService {

    List<Student> listStudents();

    List<Student> getByGrade(String studentLevel);

    Student addStudent(Student student);

    void updateStudent(long studentId, Student updateStudent);

    void deleteStudent(long studentId);

    Student findById(String studentId);
}
