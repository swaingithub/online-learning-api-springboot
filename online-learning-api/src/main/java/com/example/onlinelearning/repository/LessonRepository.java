package com.example.onlinelearning.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.onlinelearning.model.Lesson;
public interface LessonRepository extends JpaRepository<Lesson, Long> {}
