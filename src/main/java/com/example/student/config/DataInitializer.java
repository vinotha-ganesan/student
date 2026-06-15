package com.example.student.config;

import com.example.student.model.Teacher;
import com.example.student.repository.TeacherRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final TeacherRepository teacherRepository;

    public DataInitializer(TeacherRepository teacherRepository) {
        this.teacherRepository = teacherRepository;
    }

    @Override
    public void run(String... args) {

        // CREATE DEFAULT TEACHER IF NOT EXISTS
        if (teacherRepository.findByUsername("teacher1").isEmpty()) {

            Teacher teacher = new Teacher();
            teacher.setUsername("teacher1");
            teacher.setPassword("password123");
            teacher.setEmail("teacher1@spms.com");
            teacher.setFullName("John Doe");

            teacherRepository.save(teacher);

            System.out.println("✅ Demo teacher created: teacher1 / password123");
        }
    }
}