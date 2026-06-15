package com.example.student.controller;

import com.example.student.model.Student;
import com.example.student.service.StudentService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/ranking")
public class RankController {

    private final StudentService studentService;

    public RankController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public String getRanking(HttpSession session, Model model) {

        Object teacherId = session.getAttribute("teacherId");
        Object nameObj = session.getAttribute("teacherName");

        if (teacherId == null) {
            return "redirect:/login";
        }

        String teacherName = (nameObj != null) ? nameObj.toString() : "Teacher";

        List<Student> rankedStudents = studentService.getRankedStudents();

        if (rankedStudents == null) {
            rankedStudents = new ArrayList<>();
        }

        model.addAttribute("students", rankedStudents);
        model.addAttribute("teacherName", teacherName);

        return "rank-list";
    }
}