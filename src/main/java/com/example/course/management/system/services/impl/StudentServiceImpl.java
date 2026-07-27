package com.example.course.management.system.services.impl;

import com.example.course.management.system.models.Student;
import com.example.course.management.system.repositories.StudentRepository;
import com.example.course.management.system.services.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public Student getStudentById(int id) {
        return studentRepository.findById((long) id)
                .orElseThrow(() ->
                        new RuntimeException("Student not found"));
    }

    @Override
    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public Student updateStudent(int id, Student student) {

        Student existing = studentRepository.findById((long) id)
                .orElseThrow(() ->
                        new RuntimeException("Student not found"));

        existing.setName(student.getName());
        existing.setEmail(student.getEmail());

        return studentRepository.save(existing);
    }

    @Override
    public Student deleteStudentById(int id) {

        Student student = studentRepository.findById((long) id)
                .orElseThrow(() ->
                        new RuntimeException("Student not found"));

        studentRepository.deleteById((long) id);

        return student;
    }
}