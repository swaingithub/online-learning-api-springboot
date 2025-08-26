package com.example.onlinelearning.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.onlinelearning.model.Course;
public interface CourseRepository extends JpaRepository<Course, Long> {}
