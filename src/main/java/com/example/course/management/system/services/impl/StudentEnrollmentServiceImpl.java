package com.example.course.management.system.services.impl;

import com.example.course.management.system.dto.EnrollCourseRequest;
import com.example.course.management.system.dto.EnrollmentDetail;
import com.example.course.management.system.models.Course;
import com.example.course.management.system.models.Student;
import com.example.course.management.system.models.StudentEnrollment;
import com.example.course.management.system.models.enums.CourseStatus;
import com.example.course.management.system.repositories.CourseRepository;
import com.example.course.management.system.repositories.StudentEnrollmentRepository;
import com.example.course.management.system.repositories.StudentRepository;
import com.example.course.management.system.services.StudentEnrollmentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentEnrollmentServiceImpl implements StudentEnrollmentService {

    private final StudentEnrollmentRepository studentEnrollmentRepository;
    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;

    public StudentEnrollmentServiceImpl(
            StudentEnrollmentRepository studentEnrollmentRepository,
            CourseRepository courseRepository,
            StudentRepository studentRepository) {

        this.studentEnrollmentRepository = studentEnrollmentRepository;
        this.courseRepository = courseRepository;
        this.studentRepository = studentRepository;
    }

    @Override
    public List<StudentEnrollment> getAllEnrollments() {
        return studentEnrollmentRepository.findAll();
    }

    @Override
    public StudentEnrollment getEnrollmentById(int id) {
        return studentEnrollmentRepository.findById((long) id)
                .orElseThrow(() ->
                        new RuntimeException("Enrollment not found"));
    }

    @Override
    public StudentEnrollment createEnrollment(StudentEnrollment enrollment) {
        return studentEnrollmentRepository.save(enrollment);
    }

    @Override
    public StudentEnrollment updateEnrollment(int id, StudentEnrollment enrollment) {

        StudentEnrollment existing = studentEnrollmentRepository.findById((long) id)
                .orElseThrow(() ->
                        new RuntimeException("Enrollment not found"));

        existing.setStudent(enrollment.getStudent());
        existing.setCourse(enrollment.getCourse());

        return studentEnrollmentRepository.save(existing);
    }

    @Override
    public StudentEnrollment deleteEnrollmentById(int id) {

        StudentEnrollment enrollment = studentEnrollmentRepository.findById((long) id)
                .orElseThrow(() ->
                        new RuntimeException("Enrollment not found"));

        studentEnrollmentRepository.deleteById((long) id);

        return enrollment;
    }

    @Override
    public EnrollmentDetail enrollCourse(EnrollCourseRequest request) {

        Student student = studentRepository.findById(request.getStudentId())
                .orElseThrow(() ->
                        new RuntimeException("Student not found"));

        Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() ->
                        new RuntimeException("Course not found"));

        if (course.getStatus() != CourseStatus.ACTIVE) {
            throw new RuntimeException("Course is not active");
        }

        StudentEnrollment enrollment = new StudentEnrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);

        enrollment = studentEnrollmentRepository.save(enrollment);

        return new EnrollmentDetail(
                enrollment.getId(),
                student,
                course
        );
    }
}