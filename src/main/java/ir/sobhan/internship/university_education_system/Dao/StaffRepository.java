package ir.sobhan.internship.university_education_system.Dao;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import ir.sobhan.internship.university_education_system.model.Staff;

public interface StaffRepository extends JpaRepository<Staff, Long> {

    Optional<Staff> findByUsername(String username);

    boolean existsByUsername(String username);

    Optional<Staff> findByPersonnelId(String personnelId);

    boolean existsByPersonnelId(String personnelId);
}

