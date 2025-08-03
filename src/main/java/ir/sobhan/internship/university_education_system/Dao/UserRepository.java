package ir.sobhan.internship.university_education_system.Dao;

import ir.sobhan.internship.university_education_system.model.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);

    Optional<User> findByNationalId(String nationalId);

    boolean existsByUsername(String username);
    boolean existsByPhone(String phone);
    boolean existsByNationalId(String nationalId);

}

