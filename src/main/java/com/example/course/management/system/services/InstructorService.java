package com.example.course.management.system.services;

import com.example.course.management.system.dto.InstructorDetail;
import com.example.course.management.system.models.Instructor;
import com.example.course.management.system.dto.InstructorCreateRequest;
import java.util.List;

public interface InstructorService {

    List<Instructor> getAllInstructors();

    Instructor getInstructorById(int id);

    Instructor createInstructor(InstructorCreateRequest request);

    Instructor updateInstructor(int id, Instructor instructor);

    Instructor deleteInstructorById(int id);

    // NEW
    List<InstructorDetail> getInstructorDetails();
}