package com.example.onlinelearning.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import com.example.onlinelearning.model.Enrollment;
import com.example.onlinelearning.model.User;
import com.example.onlinelearning.model.Course;
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    Optional<Enrollment> findByStudentAndCourse(User student, Course course);
}
