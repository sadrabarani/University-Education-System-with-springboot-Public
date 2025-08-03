package ir.sobhan.internship.university_education_system.Dao;

import org.springframework.data.jpa.repository.JpaRepository;
import ir.sobhan.internship.university_education_system.model.entities.Term;
import java.util.Optional;

public interface TermRepository extends JpaRepository<Term, Long> {

    Optional<Term> findByTitle(String title);

    boolean existsByTitle(String title);
}
