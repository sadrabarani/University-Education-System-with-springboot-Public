package ir.sobhan.internship.university_education_system.service;


import ir.sobhan.internship.university_education_system.Dao.StaffRepository;
import ir.sobhan.internship.university_education_system.Dao.UserRepository;
import ir.sobhan.internship.university_education_system.exception.UserNotFoundByUsernameException;
import ir.sobhan.internship.university_education_system.model.Staff;
import ir.sobhan.internship.university_education_system.model.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class StaffService {
    private final StaffRepository staffRepository;
    private final UserRepository userRepository;

    public Staff createStaff(String username, String personnelNumber) {
        User user = userRepository.findByUsername(username).orElseThrow(() -> new UserNotFoundByUsernameException("User not found"));

        if (user.isActive()) {
            throw new IllegalStateException("User already active");
        }

        if (staffRepository.existsByPersonnelId(personnelNumber)) {
            throw new IllegalArgumentException("Personnel number already exists");
        }

        user.setActive(true);
        userRepository.save(user);

        Staff staff = new Staff();
        staff.setUser(user);
        staff.setPersonnelId(personnelNumber);
        return staffRepository.save(staff);
    }

    public List<Staff> listAllStaff() {
        return staffRepository.findAll();
    }

    public Optional<Staff> getByIdStaff(Long id) {
        return staffRepository.findById(id);
    }

    public Staff updateStaff(Long id, String newPersonnelNumber) {
        Staff staff = staffRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Staff not found"));

        staff.setPersonnelId(newPersonnelNumber);
        return staffRepository.save(staff);
    }

    public boolean deleteStaff(Long id) {
        Optional<Staff> staffOptional = staffRepository.findById(id);

        if (staffOptional.isEmpty()) {
            log.warn("Staff with ID {} not found for deletion", id);
            return false;
        }

        Staff staff = staffOptional.get();
        User user = staff.getUser();

        if (user != null) {
            user.setActive(false);
            userRepository.save(user);
            log.info("User with ID {} deactivated", user.getId());
        }

        staffRepository.deleteById(id);
        log.info("Staff with ID {} deleted", id);
        return true;
    }

}
