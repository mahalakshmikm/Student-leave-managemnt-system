package com.example.leavemanagement.controller;

import com.example.leavemanagement.entity.Leave;
import com.example.leavemanagement.service.LeaveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/leave")
public class LeaveController {

    @Autowired
    private LeaveService service;

    @PostMapping("/apply")
    public Leave applyLeave(@RequestBody Leave leave) {
        return service.applyLeave(leave);
    }

    @GetMapping("/all")
    public List<Leave> getAllLeaves() {
        return service.getAllLeaves();
    }

    @PutMapping("/approve/{id}")
    public Leave approveLeave(@PathVariable Long id) {
        return service.approveLeave(id);
    }

    @PutMapping("/reject/{id}")
    public Leave rejectLeave(@PathVariable Long id) {
        return service.rejectLeave(id);
    }
}