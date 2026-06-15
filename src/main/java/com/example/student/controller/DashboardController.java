package com.example.student.controller;

import com.example.student.model.Teacher;
import com.example.student.model.Student;
import com.example.student.service.StudentService;
import com.example.student.service.TeacherService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.Optional;

@Controller
public class DashboardController {

    private final StudentService studentService;
    private final TeacherService teacherService;

    public DashboardController(StudentService studentService,
                               TeacherService teacherService) {
        this.studentService = studentService;
        this.teacherService = teacherService;
    }

    // HOME
    @GetMapping("/")
    public String home() {
        return "redirect:/login";
    }

    // LOGIN PAGE
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    // LOGIN PROCESS
    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {

        var teacherOpt = teacherService.getTeacherByUsername(username);

        if (teacherOpt.isPresent() &&
            teacherOpt.get().getPassword().equals(password)) {

            Teacher teacher = teacherOpt.get();

            session.setAttribute("teacher", teacher);
            session.setAttribute("teacherId", teacher.getId());
            session.setAttribute("teacherName", teacher.getFullName());

            return "redirect:/dashboard";
        }

        model.addAttribute("error", "Invalid username or password");
        return "login";
    }

    // DASHBOARD
    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {

        if (session.getAttribute("teacherId") == null) {
            return "redirect:/login";
        }

        model.addAttribute("totalStudents", studentService.getTotalStudents());
        model.addAttribute("topPerformer", studentService.getTopPerformer());
        model.addAttribute("averagePercentage",
                String.format("%.2f", studentService.getAveragePercentage()));
        model.addAttribute("topThree", studentService.getTopThree());

        model.addAttribute("teacherName",
                session.getAttribute("teacherName"));

        return "dashboard";
    }

    // LOGOUT
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}