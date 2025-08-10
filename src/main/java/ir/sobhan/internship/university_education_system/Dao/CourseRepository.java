package ir.sobhan.internship.university_education_system.Dao;

import ir.sobhan.internship.university_education_system.model.entities.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    boolean existsByTitle(String title);
}
