package com.studentmanagementsystem.service.schoolService;

import com.studentmanagementsystem.model.schoolModel.Leave;

import java.util.List;

public interface LeaveManagementService {

    List<Leave> fullAttendanceList();

    Leave addLeave(Leave leave);

    void deleteLeave(String leaveId);
}