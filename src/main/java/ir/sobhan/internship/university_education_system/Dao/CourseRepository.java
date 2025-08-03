package ir.sobhan.internship.university_education_system.Dao;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import ir.sobhan.internship.university_education_system.model.entities.Course;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    Optional<Course> findByTitle(String title);

    boolean existsByTitle(String title);
}
