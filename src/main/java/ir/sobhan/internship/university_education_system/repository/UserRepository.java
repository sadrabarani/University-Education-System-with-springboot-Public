package ir.sobhan.internship.university_education_system.repository;

import ir.sobhan.internship.university_education_system.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);

    Optional<User> findByNationalId(String nationalId);

    boolean existsByUsername(String username);
    boolean existsByPhone(String phone);
    boolean existsByNationalId(String nationalId);
}

