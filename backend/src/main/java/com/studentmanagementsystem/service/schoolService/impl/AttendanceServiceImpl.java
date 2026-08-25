package com.studentmanagementsystem.service.schoolService.impl;

import com.studentmanagementsystem.exception.ResourceNotFoundException;
import com.studentmanagementsystem.model.schoolModel.Attendance;
import com.studentmanagementsystem.repository.schoolRepository.AttendanceRepository;
import com.studentmanagementsystem.service.schoolService.AttendanceService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
public class AttendanceServiceImpl implements AttendanceService {

    private final AttendanceRepository attendanceRepository;

    public AttendanceServiceImpl(AttendanceRepository attendanceRepository) {
        this.attendanceRepository = attendanceRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Attendance> listAttendanceByStudentId(String studentId) {
        return attendanceRepository.findByStudentId(studentId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Attendance> fullAttendanceList() {
        return attendanceRepository.findAll();
    }

    @Override
    @Transactional
    public Attendance saveAttendance(Attendance attendance) {
        return attendanceRepository.save(attendance);
    }

    @Override
    @Transactional
    public List<Attendance> saveAllAttendance(List<Attendance> attendance) {
        return attendanceRepository.saveAll(attendance);
    }

    /** R13: no longer silently ignores unknown ids - consistent with other services. */
    @Override
    @Transactional
    public void deleteAttendance(long id) {
        if (!attendanceRepository.existsById(id)) {
            throw new ResourceNotFoundException("Attendance not found with id: " + id, null);
        }
        attendanceRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Attendance> listAttendanceByDate(Date absentDate) {
        return attendanceRepository.findByAbsentDate(absentDate);
    }
}
