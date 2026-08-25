package com.studentmanagementsystem.service.schoolService;

import com.studentmanagementsystem.model.schoolModel.Attendance;

import java.util.Date;
import java.util.List;

public interface AttendanceService {

    List<Attendance> listAttendanceByStudentId(String studentId);

    List<Attendance> fullAttendanceList();

    Attendance saveAttendance(Attendance attendance);

    List<Attendance> saveAllAttendance(List<Attendance> attendance);

    void deleteAttendance(long id);

    List<Attendance> listAttendanceByDate(Date absentDate);
}