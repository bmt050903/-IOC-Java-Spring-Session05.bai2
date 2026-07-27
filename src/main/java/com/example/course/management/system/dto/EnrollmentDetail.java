package com.example.course.management.system.dto;

import com.example.course.management.system.models.Course;
import com.example.course.management.system.models.Student;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EnrollmentDetail {

    private Long id;

    private Student student;

    private Course course;

}