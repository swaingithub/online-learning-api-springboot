package com.example.onlinelearning.controller;

import com.example.onlinelearning.model.*;
import com.example.onlinelearning.repository.*;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {
    private final EnrollmentRepository enrollmentRepository;
    private final UserRepository userRepository;
    private final CourseRepository courseRepository;

    public EnrollmentController(EnrollmentRepository enrollmentRepository, UserRepository userRepository, CourseRepository courseRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.userRepository = userRepository;
        this.courseRepository = courseRepository;
    }

    @PostMapping("/{courseId}")
    public ResponseEntity<?> enroll(@AuthenticationPrincipal UserDetails ud, @PathVariable Long courseId) {
        var student = userRepository.findByEmail(ud.getUsername()).orElseThrow();
        var course = courseRepository.findById(courseId).orElse(null);
        if (course == null) return ResponseEntity.notFound().build();
        if (enrollmentRepository.findByStudentAndCourse(student, course).isPresent()) return ResponseEntity.badRequest().body("Already enrolled");
        var en = new Enrollment();
        en.setStudent(student);
        en.setCourse(course);
        return ResponseEntity.ok(enrollmentRepository.save(en));
    }
}
