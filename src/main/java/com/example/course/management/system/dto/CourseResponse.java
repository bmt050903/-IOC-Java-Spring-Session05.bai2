package com.example.course.management.system.dto;


import com.example.course.management.system.models.enums.CourseStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CourseResponse {

    private Long id;
    private String title;
    private CourseStatus status;
    private String instructorName;

}