package com.example.student.service;

import com.example.student.model.Teacher;
import com.example.student.repository.TeacherRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class TeacherService {

    private final TeacherRepository teacherRepository;

    public TeacherService(TeacherRepository teacherRepository) {
        this.teacherRepository = teacherRepository;
    }

    // GET BY USERNAME
    public Optional<Teacher> getTeacherByUsername(String username) {
        return teacherRepository.findByUsername(username);
    }

    // LOGIN VALIDATION
    public boolean validateTeacher(String username, String password) {
        Optional<Teacher> teacher = teacherRepository.findByUsername(username);

        return teacher.isPresent()
                && teacher.get().getPassword().equals(password);
    }

    // ADD TEACHER
    public Teacher addTeacher(Teacher teacher) {
        return teacherRepository.save(teacher);
    }

    // GET BY ID
    public Optional<Teacher> getTeacherById(Long id) {
        return teacherRepository.findById(id);
    }
}