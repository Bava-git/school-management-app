package com.studentmanagementsystem.service.impl;

import com.studentmanagementsystem.exception.ResourceNotFoundException;
import com.studentmanagementsystem.model.Student;
import com.studentmanagementsystem.repository.StudentRepository;
import com.studentmanagementsystem.service.StudentService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Student> listStudents() {
        return studentRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Student> getByGrade(String studentLevel) {
        return studentRepository.findByStudentLevel(studentLevel);
    }

    @Override
    @Transactional
    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    @Override
    @Transactional
    public void updateStudent(long studentId, Student updateStudent) {
        Student existing = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + studentId, null));
        BeanUtils.copyProperties(updateStudent, existing);
        studentRepository.save(existing);
    }

    @Override
    @Transactional
    public void deleteStudent(long studentId) {
        Student existing = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + studentId, null));
        studentRepository.delete(existing);
    }

    @Override
    @Transactional(readOnly = true)
    public Student findById(String studentId) {
        return studentRepository.findByStudentId(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + studentId, null));
    }
}