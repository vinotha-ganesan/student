package com.example.student.controller;

import com.example.student.model.Student;
import com.example.student.service.StudentService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // VIEW ALL STUDENTS
    @GetMapping
    public String getAllStudents(HttpSession session, Model model) {

        if (session.getAttribute("teacherId") == null) {
            return "redirect:/login";
        }

        List<Student> students = studentService.getAllStudents();
        model.addAttribute("students", students);
        model.addAttribute("teacherName", session.getAttribute("teacherName"));

        return "student-list";
    }

    // SEARCH
    @GetMapping("/search")
    public String searchStudents(@RequestParam String query,
                                 HttpSession session,
                                 Model model) {

        if (session.getAttribute("teacherId") == null) {
            return "redirect:/login";
        }

        List<Student> students = studentService.searchByName(query);

        model.addAttribute("students", students);
        model.addAttribute("searchQuery", query);
        model.addAttribute("teacherName", session.getAttribute("teacherName"));

        return "student-list";
    }

    // ADD FORM
    @GetMapping("/add")
    public String addForm(HttpSession session, Model model) {

        if (session.getAttribute("teacherId") == null) {
            return "redirect:/login";
        }

        model.addAttribute("student", new Student());
        model.addAttribute("teacherName", session.getAttribute("teacherName"));

        return "add-student";
    }

    // SAVE STUDENT
    @PostMapping("/add")
    public String saveStudent(@ModelAttribute Student student,
                              HttpSession session,
                              RedirectAttributes redirectAttributes) {

        if (session.getAttribute("teacherId") == null) {
            return "redirect:/login";
        }

        studentService.addStudent(student);

        redirectAttributes.addFlashAttribute(
                "success",
                "Student added successfully!");

        return "redirect:/students/add";
    }

    // EDIT FORM
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable int id,
                           HttpSession session,
                           Model model) {

        if (session.getAttribute("teacherId") == null) {
            return "redirect:/login";
        }

        Optional<Student> student = studentService.getStudentById(id);

        if (student.isPresent()) {
            model.addAttribute("student", student.get());
            model.addAttribute("teacherName", session.getAttribute("teacherName"));
            return "edit-student";
        }

        return "redirect:/students";
    }

    // UPDATE
    @PostMapping("/edit/{id}")
    public String updateStudent(@PathVariable int id,
                                @ModelAttribute Student student,
                                HttpSession session,
                                RedirectAttributes redirectAttributes) {

        if (session.getAttribute("teacherId") == null) {
            return "redirect:/login";
        }

        student.setId(id);
        studentService.updateStudent(student);

        redirectAttributes.addFlashAttribute(
                "success",
                "Student updated successfully!");

        return "redirect:/students";
    }

    // DELETE
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable int id,
                                HttpSession session,
                                RedirectAttributes redirectAttributes) {

        if (session.getAttribute("teacherId") == null) {
            return "redirect:/login";
        }

        studentService.deleteStudent(id);

        redirectAttributes.addFlashAttribute(
                "success",
                "Student deleted successfully!");

        return "redirect:/students";
    }
}