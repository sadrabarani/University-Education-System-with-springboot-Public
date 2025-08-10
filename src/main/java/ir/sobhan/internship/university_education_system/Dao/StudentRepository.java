package ir.sobhan.internship.university_education_system.Dao;

import ir.sobhan.internship.university_education_system.model.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByUserUsername(String username);

    boolean existsByUserUsername(String studentUsername);
}
