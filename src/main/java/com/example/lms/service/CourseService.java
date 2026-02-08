package com.example.lms.service;

import com.example.lms.repository.CourseRepository;
import com.example.lms.model.Course;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository){
        this.courseRepository = courseRepository;
    }

    public List<Course> getAllCourses(){
        return courseRepository.findAll();
    }

    public Course saveCourse(Course course){
        return courseRepository.save(course);
    }
    public Course findById(Long id) {
        return courseRepository.findById(id).orElse(null);
    }

}
