package ir.sobhan.internship.university_education_system.repository;

import ir.sobhan.internship.university_education_system.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByStudentId(String studentId);

    boolean existsByStudentId(String studentId);

    @Query("SELECT s FROM Student s WHERE s.degree = :degree")
    List<Student> findByDegree(@Param("degree") Student.Degree degree);
}
