package com.example.lms.controller;

import com.example.lms.service.EnrollmentService;
import com.example.lms.model.User;
import jakarta.servlet.http.HttpSession;
import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final EnrollmentService enrollmentService;

    public DashboardController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model){
        User user = (User) session.getAttribute("loggedUser");
        if(user == null){
            return "redirect:/login";
        }
        model.addAttribute("user",user);
        model.addAttribute("enrollments",enrollmentService.getEnrollmentsByUser(user));
        return "dashboard";
    }

}
