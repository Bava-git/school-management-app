package com.studentmanagementsystem.controller.schoolController;

import com.studentmanagementsystem.model.schoolModel.Attendance;
import com.studentmanagementsystem.service.schoolService.AttendanceService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("studentreport/attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @GetMapping("/{studentId}")
    public ResponseEntity<List<Attendance>> listAttendanceByStudentId(@PathVariable String studentId) {
        return ResponseEntity.ok(attendanceService.listAttendanceByStudentId(studentId));
    }

    @GetMapping
    public ResponseEntity<List<Attendance>> fullAttendanceList() {
        return ResponseEntity.ok(attendanceService.fullAttendanceList());
    }

    @PostMapping("/add")
    public ResponseEntity<Attendance> saveAttendance(@RequestBody Attendance attendance) {
        return ResponseEntity.status(HttpStatus.CREATED).body(attendanceService.saveAttendance(attendance));
    }

    @PostMapping("/addall")
    public ResponseEntity<List<Attendance>> saveAllAttendance(@RequestBody List<Attendance> attendance) {
        return ResponseEntity.status(HttpStatus.CREATED).body(attendanceService.saveAllAttendance(attendance));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteAttendance(@PathVariable long id) {
        attendanceService.deleteAttendance(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/date/{absentDate}")
    public ResponseEntity<List<Attendance>> listAttendanceByDate(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Date absentDate) {
        return ResponseEntity.ok(attendanceService.listAttendanceByDate(absentDate));
    }
}