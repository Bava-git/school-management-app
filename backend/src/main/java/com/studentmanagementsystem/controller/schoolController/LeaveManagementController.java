package com.studentmanagementsystem.controller.schoolController;

import com.studentmanagementsystem.model.schoolModel.Leave;
import com.studentmanagementsystem.service.schoolService.LeaveManagementService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("school/leavemanagement")
public class LeaveManagementController {

    private final LeaveManagementService leaveManagementService;

    public LeaveManagementController(LeaveManagementService leaveManagementService) {
        this.leaveManagementService = leaveManagementService;
    }

    @GetMapping
    public ResponseEntity<List<Leave>> fullLeaveList() {
        return ResponseEntity.ok(leaveManagementService.fullAttendanceList());
    }

    @PostMapping("/add")
    public ResponseEntity<Leave> addLeave(@RequestBody Leave leave) {
        return ResponseEntity.status(HttpStatus.CREATED).body(leaveManagementService.addLeave(leave));
    }

    @DeleteMapping("/delete/{leaveId}")
    public ResponseEntity<Void> deleteLeave(@PathVariable String leaveId) {
        leaveManagementService.deleteLeave(leaveId);
        return ResponseEntity.noContent().build();
    }
}