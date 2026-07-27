package com.example.course.management.system.services;

import com.example.course.management.system.dto.CourseCreateRequest;
import com.example.course.management.system.dto.CourseResponse;
import com.example.course.management.system.dto.CourseUpdateRequest;
import com.example.course.management.system.models.Course;
import com.example.course.management.system.responses.PageResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;

import java.util.List;

public interface CourseService {

    // GET ALL
    List<Course> getAllCourses();

    // GET ALL WITH PAGING & SORT
    PageResponse<CourseResponse> getPagedCourses(
            int page,
            int size,
            String sortBy,
            Sort.Direction direction
    );

    // GET BY ID
    Course getCourseById(int id);

    // CREATE
    Course createCourse(CourseCreateRequest request);

    // UPDATE
    Course updateCourse(int id, CourseUpdateRequest request);

    // DELETE
    void deleteCourseById(int id);
}