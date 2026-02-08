package com.example.lms.service;

import com.example.lms.model.Course;
import com.example.lms.model.Enrollment;
import com.example.lms.model.User;
import com.example.lms.repository.EnrollmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository){
        this.enrollmentRepository = enrollmentRepository;
    }
    public boolean enroll(User user, Course course) {

        if (enrollmentRepository.existsByUserAndCourse(user, course)) {
            return false;
        }
        Enrollment enrollment = new Enrollment(user, course);
        enrollmentRepository.save(enrollment);
        return true;
    }
    public List<Enrollment> getEnrollmentsByUser(User user){
        return enrollmentRepository.findByUser(user);
    }
}
