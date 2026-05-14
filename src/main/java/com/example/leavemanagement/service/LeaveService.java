package com.example.leavemanagement.service;

import com.example.leavemanagement.entity.Leave;
import com.example.leavemanagement.repository.LeaveRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeaveService {

    @Autowired
    private LeaveRepository repository;

    public Leave applyLeave(Leave leave) {
        leave.setStatus("Pending");
        return repository.save(leave);
    }

    public List<Leave> getAllLeaves() {
        return repository.findAll();
    }

    public Leave approveLeave(Long id) {

        Leave leave = repository.findById(id).orElse(null);

        if (leave != null) {
            leave.setStatus("Approved");
            return repository.save(leave);
        }

        return null;
    }

    public Leave rejectLeave(Long id) {

        Leave leave = repository.findById(id).orElse(null);

        if (leave != null) {
            leave.setStatus("Rejected");
            return repository.save(leave);
        }

        return null;
    }

    public List<Leave> getLeaveByStudentName(String studentName) {

        return repository.findByStudentName(studentName);

    }
}