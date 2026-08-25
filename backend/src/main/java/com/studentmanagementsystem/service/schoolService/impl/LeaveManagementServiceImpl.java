package com.studentmanagementsystem.service.schoolService.impl;

import com.studentmanagementsystem.model.schoolModel.Leave;
import com.studentmanagementsystem.repository.schoolRepository.LeaveManagementRepository;
import com.studentmanagementsystem.service.schoolService.LeaveManagementService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class LeaveManagementServiceImpl implements LeaveManagementService {

    private final LeaveManagementRepository leaveManagementRepository;

    public LeaveManagementServiceImpl(LeaveManagementRepository leaveManagementRepository) {
        this.leaveManagementRepository = leaveManagementRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Leave> fullAttendanceList() {
        return leaveManagementRepository.findAll();
    }

    @Override
    @Transactional
    public Leave addLeave(Leave leave) {
        return leaveManagementRepository.save(leave);
    }

    @Override
    @Transactional
    public void deleteLeave(String leaveId) {
        if (!leaveManagementRepository.existsById(leaveId)) {
            throw new com.studentmanagementsystem.exception.ResourceNotFoundException(
                    "Leave not found with id: " + leaveId, null);
        }
        leaveManagementRepository.deleteByLeaveId(leaveId);
    }
}