package com.studentmanagementsystem.service;

import com.studentmanagementsystem.model.Teacher;

import java.util.List;

public interface TeacherService {

    List<Teacher> listTeachers();

    Teacher getTeacherById(long id);

    Teacher addTeacher(Teacher teacher);

    void updateTeacher(long teacherId, Teacher teacher);

    void deleteTeacher(long teacherId);

    Teacher getTeacherByTeacherId(long teacherId);
}
