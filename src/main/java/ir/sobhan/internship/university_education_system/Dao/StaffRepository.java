package ir.sobhan.internship.university_education_system.Dao;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

import ir.sobhan.internship.university_education_system.model.entities.Staff;

public interface StaffRepository extends JpaRepository<Staff, Long> {

    Optional<Staff> findByUserUsername(String username);

    boolean existsByUserUsername(String username);

    Optional<Staff> findByUserNationalId(String nationalId);

    boolean existsByPersonnelId(String personnelId);
}

