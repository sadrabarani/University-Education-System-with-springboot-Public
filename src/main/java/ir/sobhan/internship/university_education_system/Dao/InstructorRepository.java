package ir.sobhan.internship.university_education_system.Dao;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import ir.sobhan.internship.university_education_system.model.entities.Instructor;

public interface InstructorRepository extends JpaRepository<Instructor, Long> {
    boolean existsByUserUsername(String username);
    Optional<Instructor> findByUserUsername(String username);
}
