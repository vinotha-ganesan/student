package com.example.student.service;

import com.example.student.model.Student;
import com.example.student.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.ArrayList;
@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // ================= CRUD =================

    public Student addStudent(Student student) {
        student.calculate();
        return studentRepository.save(student);
    }

    public Student updateStudent(Student student) {
        student.calculate();
        return studentRepository.save(student);
    }

    public void deleteStudent(int id) {
        studentRepository.deleteById(id);
    }

    public Optional<Student> getStudentById(int id) {
        return studentRepository.findById(id);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public List<Student> searchByName(String name) {
        return studentRepository.findByNameContainingIgnoreCase(name);
    }

    public List<Student> getByDept(String dept) {
        return studentRepository.findByDept(dept);
    }

    // ================= RANKING =================

    public List<Student> getRankedStudents() {

        List<Student> list = studentRepository.findAll();

        if (list == null) {
            return new ArrayList<>();
        }

        list.forEach(Student::calculate);

        list.sort((a, b) -> Double.compare(
                b.getPercentage(),
                a.getPercentage()
        ));

        int rank = 1;

        for (int i = 0; i < list.size(); i++) {
            Student s = list.get(i);

            if (i > 0 &&
                list.get(i).getPercentage() == list.get(i - 1).getPercentage()) {
                // same rank
            } else {
                rank = i + 1;
            }

            s.setRank(rank);
        }

        return list;
    }

    // ================= ANALYTICS =================

    public Student getTopPerformer() {
        return studentRepository.findAll()
                .stream()
                .max(Comparator.comparingDouble(Student::getPercentage))
                .orElse(null);
    }

    public double getAveragePercentage() {
        return studentRepository.findAll()
                .stream()
                .mapToDouble(Student::getPercentage)
                .average()
                .orElse(0.0);
    }

    public long getTotalStudents() {
        return studentRepository.count();
    }

    public List<Student> getTopThree() {
        return studentRepository.findAll()
                .stream()
                .sorted(Comparator.comparingDouble(Student::getPercentage).reversed())
                .limit(3)
                .toList();
    }
}