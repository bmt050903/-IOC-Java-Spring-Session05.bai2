package com.example.course.management.system.services;

import com.example.course.management.system.dto.EnrollCourseRequest;
import com.example.course.management.system.dto.EnrollmentDetail;
import com.example.course.management.system.models.StudentEnrollment;

import java.util.List;

public interface StudentEnrollmentService {

    List<StudentEnrollment> getAllEnrollments();

    StudentEnrollment getEnrollmentById(int id);

    StudentEnrollment createEnrollment(StudentEnrollment enrollment);

    StudentEnrollment updateEnrollment(int id, StudentEnrollment enrollment);

    StudentEnrollment deleteEnrollmentById(int id);

    EnrollmentDetail enrollCourse(EnrollCourseRequest request);
}