package com.example.course.management.system.services.impl;

import com.example.course.management.system.dto.CourseCreateRequest;
import com.example.course.management.system.dto.CourseResponse;
import com.example.course.management.system.dto.CourseUpdateRequest;
import com.example.course.management.system.models.Course;
import com.example.course.management.system.models.Instructor;
import com.example.course.management.system.repositories.CourseRepository;
import com.example.course.management.system.repositories.InstructorRepository;
import com.example.course.management.system.responses.PageResponse;
import com.example.course.management.system.services.CourseService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;

    public CourseServiceImpl(CourseRepository courseRepository,
                             InstructorRepository instructorRepository) {
        this.courseRepository = courseRepository;
        this.instructorRepository = instructorRepository;
    }

    @Override
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    @Override
    public PageResponse<CourseResponse> getPagedCourses(
            int page,
            int size,
            String sortBy,
            Sort.Direction direction
    ) {

        if (page < 0) {
            page = 0;
        }

        Sort sort = (sortBy == null || sortBy.isBlank())
                ? Sort.by(direction, "id")
                : Sort.by(direction, sortBy);

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Course> coursePage = courseRepository.findAll(pageable);

        Page<CourseResponse> dtoPage = coursePage.map(course ->
                new CourseResponse(
                        course.getId(),
                        course.getTitle(),
                        course.getStatus(),
                        course.getInstructor() != null
                                ? course.getInstructor().getName()
                                : null
                )
        );

        return new PageResponse<>(
                dtoPage.getContent(),
                dtoPage.getNumber(),
                dtoPage.getSize(),
                dtoPage.getTotalElements(),
                dtoPage.getTotalPages(),
                dtoPage.isLast()
        );
    }

    @Override
    public Course getCourseById(int id) {
        return courseRepository.findById((long) id)
                .orElseThrow(() ->
                        new RuntimeException("Course not found"));
    }

    @Override
    public Course createCourse(CourseCreateRequest request) {

        Instructor instructor = instructorRepository.findById(request.getInstructorId())
                .orElseThrow(() ->
                        new RuntimeException("Instructor not found"));

        Course course = new Course();

        course.setTitle(request.getTitle());
        course.setStatus(request.getStatus());
        course.setInstructor(instructor);

        return courseRepository.save(course);
    }

    @Override
    public Course updateCourse(int id, CourseUpdateRequest request) {

        Course course = courseRepository.findById((long) id)
                .orElseThrow(() ->
                        new RuntimeException("Course not found"));

        Instructor instructor = instructorRepository.findById(request.getInstructorId())
                .orElseThrow(() ->
                        new RuntimeException("Instructor not found"));

        course.setTitle(request.getTitle());
        course.setStatus(request.getStatus());
        course.setInstructor(instructor);

        return courseRepository.save(course);
    }

    @Override
    public void deleteCourseById(int id) {

        Course course = courseRepository.findById((long) id)
                .orElseThrow(() ->
                        new RuntimeException("Course not found"));

        courseRepository.delete(course);

    }
}