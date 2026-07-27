package com.example.course.management.system.services;

import com.example.course.management.system.models.Student;

import java.util.List;

public interface StudentService {

    List<Student> getAllStudents();

    Student getStudentById(int id);

    Student createStudent(Student student);

    Student updateStudent(int id, Student student);

    Student deleteStudentById(int id);
}