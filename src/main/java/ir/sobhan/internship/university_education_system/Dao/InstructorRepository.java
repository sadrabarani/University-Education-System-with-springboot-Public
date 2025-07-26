package ir.sobhan.internship.university_education_system.Dao;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import ir.sobhan.internship.university_education_system.model.Instructor;

public interface InstructorRepository extends JpaRepository<Instructor, Long> {

    Optional<Instructor> findByUsername(String username);

    boolean existsByUsername(String username);
}
