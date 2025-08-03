package ir.sobhan.internship.university_education_system.Dao;

import ir.sobhan.internship.university_education_system.model.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByStudentId(String studentId);

    Optional<Student> findByUserUsername(String username);

    boolean existsByStudentId(String studentId);

    boolean existsByUserUsername(String studentUsername);

    @Query("SELECT s FROM Student s WHERE s.degree = :degree")
    List<Student> findByDegree(@Param("degree") Student.Degree degree);
}
