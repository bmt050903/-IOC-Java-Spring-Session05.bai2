package com.example.course.management.system.controllers;

import com.example.course.management.system.models.Student;
import com.example.course.management.system.responses.ApiResponse;
import com.example.course.management.system.services.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<ApiResponse<List<Student>>> getAllStudents() {
        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Fetched students successfully",
                        studentService.getAllStudents()
                )
        );
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> getStudentById(@PathVariable int id) {

        try {
            return ResponseEntity.ok(
                    new ApiResponse<>(
                            true,
                            "Student found",
                            studentService.getStudentById(id)
                    )
            );
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(
                            new ApiResponse<>(
                                    false,
                                    e.getMessage(),
                                    null
                            )
                    );
        }
    }

    // CREATE
    @PostMapping
    public ResponseEntity<ApiResponse<Student>> createStudent(
            @RequestBody Student student) {

        Student newStudent = studentService.createStudent(student);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        new ApiResponse<>(
                                true,
                                "Student created successfully",
                                newStudent
                        )
                );
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> updateStudent(
            @PathVariable int id,
            @RequestBody Student student) {

        try {

            Student updatedStudent =
                    studentService.updateStudent(id, student);

            return ResponseEntity.ok(
                    new ApiResponse<>(
                            true,
                            "Student updated successfully",
                            updatedStudent
                    )
            );

        } catch (RuntimeException e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(
                            new ApiResponse<>(
                                    false,
                                    e.getMessage(),
                                    null
                            )
                    );
        }
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> deleteStudent(
            @PathVariable int id) {

        try {

            studentService.deleteStudentById(id);

            return ResponseEntity.ok(
                    new ApiResponse<>(
                            true,
                            "Student deleted successfully",
                            null
                    )
            );

        } catch (RuntimeException e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(
                            new ApiResponse<>(
                                    false,
                                    e.getMessage(),
                                    null
                            )
                    );
        }
    }
}