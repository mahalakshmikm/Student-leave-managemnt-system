package com.example.leavemanagement.controller;

import com.example.leavemanagement.entity.Leave;
import com.example.leavemanagement.service.LeaveService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class WebController {

    @Autowired
    private LeaveService service;

    // HOME PAGE

    @GetMapping("/")
    public String home() {

        return "index";
    }
    @GetMapping("/track-page")
    public String trackPage() {

        return "track-search";
    }

    // TRACK LEAVE STATUS

    @GetMapping("/track")
    public String trackLeave(@RequestParam String studentName,
                             Model model) {

        model.addAttribute(
                "leaves",
                service.getLeaveByStudentName(studentName)
        );

        return "track";
    }

    // APPLY LEAVE

    @PostMapping("/leave/apply-form")
    public String applyLeave(@RequestParam String studentName,
                             @RequestParam String usn,
                             @RequestParam String reason,
                             @RequestParam String leaveDate) {

        Leave leave = new Leave();

        leave.setStudentName(studentName);

        leave.setUsn(usn);

        leave.setReason(reason);

        leave.setLeaveDate(leaveDate);

        service.applyLeave(leave);

        return "redirect:/";
    }
    // ADMIN PAGE

    @GetMapping("/admin")
    public String admin(Model model) {

        model.addAttribute(
                "leaves",
                service.getAllLeaves()
        );

        return "admin";
    }

    // APPROVE LEAVE

    @GetMapping("/approve/{id}")
    public String approve(@PathVariable Long id) {

        service.approveLeave(id);

        return "redirect:/admin";
    }

    // REJECT LEAVE

    @GetMapping("/reject/{id}")
    public String reject(@PathVariable Long id) {

        service.rejectLeave(id);

        return "redirect:/admin";
    }
}