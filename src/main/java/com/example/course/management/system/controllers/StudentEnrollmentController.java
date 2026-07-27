package com.example.course.management.system.controllers;

import com.example.course.management.system.dto.EnrollCourseRequest;
import com.example.course.management.system.dto.EnrollmentDetail;
import com.example.course.management.system.models.StudentEnrollment;
import com.example.course.management.system.services.StudentEnrollmentService;
import com.example.course.management.system.responses.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/enrollments")
public class StudentEnrollmentController {

    private final StudentEnrollmentService studentEnrollmentService;

    public StudentEnrollmentController(StudentEnrollmentService studentEnrollmentService) {
        this.studentEnrollmentService = studentEnrollmentService;
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<ApiResponse<List<StudentEnrollment>>> getAllEnrollments() {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Fetched enrollments successfully",
                        studentEnrollmentService.getAllEnrollments()
                )
        );
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> getEnrollmentById(@PathVariable int id) {

        try {

            return ResponseEntity.ok(
                    new ApiResponse<>(
                            true,
                            "Enrollment found",
                            studentEnrollmentService.getEnrollmentById(id)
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
    public ResponseEntity<ApiResponse<StudentEnrollment>> createEnrollment(
            @RequestBody StudentEnrollment enrollment) {

        StudentEnrollment newEnrollment =
                studentEnrollmentService.createEnrollment(enrollment);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        new ApiResponse<>(
                                true,
                                "Enrollment created successfully",
                                newEnrollment
                        )
                );
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> updateEnrollment(
            @PathVariable int id,
            @RequestBody StudentEnrollment enrollment) {

        try {

            StudentEnrollment updatedEnrollment =
                    studentEnrollmentService.updateEnrollment(id, enrollment);

            return ResponseEntity.ok(
                    new ApiResponse<>(
                            true,
                            "Enrollment updated successfully",
                            updatedEnrollment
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
    public ResponseEntity<ApiResponse<?>> deleteEnrollment(
            @PathVariable int id) {

        try {

            studentEnrollmentService.deleteEnrollmentById(id);

            return ResponseEntity.ok(
                    new ApiResponse<>(
                            true,
                            "Enrollment deleted successfully",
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

    // ENROLL COURSE
    @PostMapping("/course")
    public ResponseEntity<ApiResponse<?>> enrollCourse(
            @RequestBody EnrollCourseRequest request) {

        try {

            EnrollmentDetail enrollmentDetail =
                    studentEnrollmentService.enrollCourse(request);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(
                            new ApiResponse<>(
                                    true,
                                    "Enroll course successfully",
                                    enrollmentDetail
                            )
                    );

        } catch (RuntimeException e) {

            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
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