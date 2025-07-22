package ir.sobhan.internship.university_education_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import ir.sobhan.internship.university_education_system.model.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {

    Optional<Course> findByTitle(String title);

    boolean existsByTitle(String title);
}
