package com.example.course.management.system.controllers;

import com.example.course.management.system.dto.CourseCreateRequest;
import com.example.course.management.system.dto.CourseResponse;
import com.example.course.management.system.dto.CourseUpdateRequest;
import com.example.course.management.system.models.Course;
import com.example.course.management.system.responses.ApiResponse;
import com.example.course.management.system.responses.PageResponse;
import com.example.course.management.system.services.CourseService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    // GET ALL (Paging + Sort)
    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<CourseResponse>>> getAllCourses(

            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortBy,
            @RequestParam(defaultValue = "DESC") Sort.Direction direction

    ) {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Fetched courses successfully",
                        courseService.getPagedCourses(
                                page,
                                size,
                                sortBy,
                                direction
                        )
                )
        );
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> getCourseById(@PathVariable int id) {

        try {

            return ResponseEntity.ok(
                    new ApiResponse<>(
                            true,
                            "Course found",
                            courseService.getCourseById(id)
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
    public ResponseEntity<ApiResponse<Course>> createCourse(
            @RequestBody CourseCreateRequest request) {

        Course newCourse = courseService.createCourse(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        new ApiResponse<>(
                                true,
                                "Course created successfully",
                                newCourse
                        )
                );
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> updateCourse(
            @PathVariable int id,
            @RequestBody CourseUpdateRequest request) {

        Course updatedCourse = courseService.updateCourse(id, request);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Course updated successfully",
                        updatedCourse
                )
        );
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> deleteCourse(@PathVariable int id) {

        try {

            courseService.deleteCourseById(id);

            return ResponseEntity.ok(
                    new ApiResponse<>(
                            true,
                            "Course deleted successfully",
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