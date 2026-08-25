package com.studentmanagementsystem.service.impl;

import com.studentmanagementsystem.exception.ResourceNotFoundException;
import com.studentmanagementsystem.model.Teacher;
import com.studentmanagementsystem.repository.TeacherRepository;
import com.studentmanagementsystem.service.TeacherService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TeacherServiceImpl implements TeacherService {

    private final TeacherRepository teacherRepository;

    public TeacherServiceImpl(TeacherRepository teacherRepository) {
        this.teacherRepository = teacherRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Teacher> listTeachers() {
        return teacherRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Teacher getTeacherById(long id) {
        return teacherRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Teacher not found with id: " + id, null));
    }

    @Override
    @Transactional
    public Teacher addTeacher(Teacher teacher) {
        return teacherRepository.save(teacher);
    }

    @Override
    @Transactional
    public void updateTeacher(long teacherId, Teacher updateTeacher) {
        Teacher existing = teacherRepository.findById(teacherId)
                .orElseThrow(() -> new ResourceNotFoundException("Teacher not found with id: " + teacherId, null));
        // R12: unified on the same BeanUtils copy strategy as StudentServiceImpl.
        // Caveat (both services): properties that are null on the request overwrite
        // existing values; a null-ignoring copy (MapStruct / manual checks) is deferred.
        BeanUtils.copyProperties(updateTeacher, existing);
        teacherRepository.save(existing);
    }

    @Override
    @Transactional
    public void deleteTeacher(long teacherId) {
        Teacher existing = teacherRepository.findById(teacherId)
                .orElseThrow(() -> new ResourceNotFoundException("Teacher not found with id: " + teacherId, null));
        teacherRepository.delete(existing);
    }

    @Override
    @Transactional(readOnly = true)
    public Teacher getTeacherByTeacherId(long teacherId) {
        return teacherRepository.findByTeacherId(teacherId)
                .orElseThrow(() -> new ResourceNotFoundException("Teacher not found with id: " + teacherId, null));
    }
}