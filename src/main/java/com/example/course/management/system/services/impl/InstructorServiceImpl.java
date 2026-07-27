package com.example.course.management.system.services.impl;

import com.example.course.management.system.dto.CourseInfo;
import com.example.course.management.system.dto.InstructorDetail;
import com.example.course.management.system.models.Course;
import com.example.course.management.system.models.StudentEnrollment;
import com.example.course.management.system.models.Instructor;
import com.example.course.management.system.models.enums.CourseStatus;
import com.example.course.management.system.repositories.CourseRepository;
import com.example.course.management.system.repositories.InstructorRepository;
import com.example.course.management.system.services.InstructorService;
import com.example.course.management.system.repositories.StudentEnrollmentRepository;
import org.springframework.stereotype.Service;
import com.example.course.management.system.dto.InstructorCreateRequest;
import java.util.ArrayList;
import java.util.List;

@Service
public class InstructorServiceImpl implements InstructorService {

    private final InstructorRepository instructorRepository;
    private final CourseRepository courseRepository;
    private final StudentEnrollmentRepository studentEnrollmentRepository;

    public InstructorServiceImpl(
            InstructorRepository instructorRepository,
            CourseRepository courseRepository,
            StudentEnrollmentRepository studentEnrollmentRepository) {

        this.instructorRepository = instructorRepository;
        this.courseRepository = courseRepository;
        this.studentEnrollmentRepository = studentEnrollmentRepository;
    }

    @Override
    public List<Instructor> getAllInstructors() {
        return instructorRepository.findAll();
    }

    @Override
    public Instructor getInstructorById(int id) {
        return instructorRepository.findById((long) id)
                .orElseThrow(() ->
                        new RuntimeException("Instructor not found"));
    }

    @Override
    public Instructor createInstructor(InstructorCreateRequest request) {

        Instructor instructor = new Instructor();

        instructor.setName(request.getName());
        instructor.setEmail(request.getEmail());

        return instructorRepository.save(instructor);
    }

    @Override
    public Instructor updateInstructor(int id, Instructor instructor) {

        Instructor existing = instructorRepository.findById((long) id)
                .orElseThrow(() ->
                        new RuntimeException("Instructor not found"));

        existing.setName(instructor.getName());
        existing.setEmail(instructor.getEmail());

        return instructorRepository.save(existing);
    }

    @Override
    public Instructor deleteInstructorById(int id) {

        Instructor instructor = instructorRepository.findById((long) id)
                .orElseThrow(() ->
                        new RuntimeException("Instructor not found"));

        instructorRepository.deleteById((long) id);

        return instructor;
    }

    @Override
    public List<InstructorDetail> getInstructorDetails() {

        List<InstructorDetail> result = new ArrayList<>();

        for (Instructor instructor : instructorRepository.findAll()) {

            List<CourseInfo> courseInfos = new ArrayList<>();

            for (Course course : courseRepository.findAll()) {

                // Course thuộc Instructor
                if (!course.getInstructor().getId().equals(instructor.getId())) {
                    continue;
                }

                // Course phải ACTIVE
                if (course.getStatus() != CourseStatus.ACTIVE) {
                    continue;
                }

                // Course phải có ít nhất 1 Enrollment
                boolean hasEnrollment = false;

                for (StudentEnrollment enrollment : studentEnrollmentRepository.findAll()) {

                    if (enrollment.getCourse().getId().equals(course.getId())) {
                        hasEnrollment = true;
                        break;
                    }
                }
                if (!hasEnrollment) {
                    continue;
                }

                courseInfos.add(
                        new CourseInfo(
                                course.getId(),
                                course.getTitle(),
                                course.getStatus().name()
                        )
                );
            }

            result.add(
                    new InstructorDetail(
                            instructor.getId(),
                            instructor.getName(),
                            instructor.getEmail(),
                            courseInfos
                    )
            );
        }

        return result;
    }
}