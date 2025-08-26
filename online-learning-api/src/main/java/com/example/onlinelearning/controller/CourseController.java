package com.example.onlinelearning.controller;

import com.example.onlinelearning.model.*;
import com.example.onlinelearning.repository.*;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
    private final CourseRepository courseRepository;
    private final LessonRepository lessonRepository;
    private final UserRepository userRepository;

    public CourseController(CourseRepository courseRepository, LessonRepository lessonRepository, UserRepository userRepository) {
        this.courseRepository = courseRepository;
        this.lessonRepository = lessonRepository;
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<Course> all() {
        return courseRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<?> create(@AuthenticationPrincipal UserDetails ud, @Valid @RequestBody Course c) {
        var user = userRepository.findByEmail(ud.getUsername()).orElseThrow();
        c.setId(null);
        c.setInstructor(user);
        return ResponseEntity.ok(courseRepository.save(c));
    }

    @PostMapping("/{id}/lessons")
    public ResponseEntity<?> addLesson(@PathVariable Long id, @Valid @RequestBody Lesson l) {
        var course = courseRepository.findById(id).orElse(null);
        if (course == null) return ResponseEntity.notFound().build();
        l.setId(null);
        l.setCourse(course);
        return ResponseEntity.ok(lessonRepository.save(l));
    }
}
