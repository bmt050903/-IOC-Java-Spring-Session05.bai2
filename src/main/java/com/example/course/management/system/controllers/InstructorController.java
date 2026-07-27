package com.example.course.management.system.controllers;

import com.example.course.management.system.dto.InstructorDetail;
import com.example.course.management.system.models.Instructor;
import com.example.course.management.system.responses.ApiResponse;
import com.example.course.management.system.services.InstructorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.course.management.system.dto.InstructorCreateRequest;
import java.util.List;

@RestController
@RequestMapping("/api/v1/instructors")
public class InstructorController {

    private final InstructorService instructorService;

    public InstructorController(InstructorService instructorService) {
        this.instructorService = instructorService;
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<ApiResponse<List<Instructor>>> getAllInstructors() {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Fetched instructors successfully",
                        instructorService.getAllInstructors()
                )
        );
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> getInstructorById(@PathVariable int id) {

        try {

            return ResponseEntity.ok(
                    new ApiResponse<>(
                            true,
                            "Instructor found",
                            instructorService.getInstructorById(id)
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
    // CREATE
    @PostMapping
    public ResponseEntity<ApiResponse<Instructor>> createInstructor(
            @RequestBody InstructorCreateRequest request) {

        Instructor newInstructor =
                instructorService.createInstructor(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        new ApiResponse<>(
                                true,
                                "Instructor created successfully",
                                newInstructor
                        )
                );
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> updateInstructor(
            @PathVariable int id,
            @RequestBody Instructor instructor) {

        try {

            Instructor updatedInstructor =
                    instructorService.updateInstructor(id, instructor);

            return ResponseEntity.ok(
                    new ApiResponse<>(
                            true,
                            "Instructor updated successfully",
                            updatedInstructor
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
    public ResponseEntity<ApiResponse<?>> deleteInstructor(
            @PathVariable int id) {

        try {

            instructorService.deleteInstructorById(id);

            return ResponseEntity.ok(
                    new ApiResponse<>(
                            true,
                            "Instructor deleted successfully",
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

    // GET INSTRUCTOR DETAILS
    @GetMapping("/details")
    public ResponseEntity<ApiResponse<List<InstructorDetail>>> getInstructorDetails() {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Fetched instructor details successfully",
                        instructorService.getInstructorDetails()
                )
        );
    }
}