package ir.sobhan.internship.university_education_system.service;


import ir.sobhan.internship.university_education_system.Dao.StaffRepository;
import ir.sobhan.internship.university_education_system.Dao.UserRepository;
import ir.sobhan.internship.university_education_system.exception.NotFoundExceptions.UserNotFoundByIdException;
import ir.sobhan.internship.university_education_system.exception.NotFoundExceptions.UserNotFoundByUsernameException;
import ir.sobhan.internship.university_education_system.exception.UserHasRoleException;
import ir.sobhan.internship.university_education_system.model.entities.Role;
import ir.sobhan.internship.university_education_system.model.entities.Staff;
import ir.sobhan.internship.university_education_system.model.entities.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@Slf4j
@RequiredArgsConstructor
public class StaffService {
    private final StaffRepository staffRepository;
    private final UserRepository userRepository;

    public Staff createStaff(String username, String personnelNumber) throws UserHasRoleException, UserNotFoundByUsernameException {
        User user = userRepository.findByUsername(username).orElseThrow(() -> new UserNotFoundByUsernameException("User not found"));

        if (user.isActive()) {
            throw new UserHasRoleException("User already active");
        }

        if (staffRepository.existsByPersonnelId(personnelNumber)) {
            throw new IllegalArgumentException("Personnel number already exists");
        }

        user.setActive(true);
        user.getRoles().add(Role.STAFF);
        userRepository.save(user);

        Staff staff = Staff.builder()
                .personnelId(personnelNumber)
                .user(user)
                .build();
        return staffRepository.save(staff);
    }

    public List<Staff> listAllStaff() {
        return staffRepository.findAll();
    }

    public Staff getByIdStaff(Long id) throws UserNotFoundByIdException {
        return staffRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundByIdException(id));
    }


    public Staff updateStaff(Long id, String newPersonnelNumber) {
        Staff staff = staffRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Staff not found"));

        staff.setPersonnelId(newPersonnelNumber);
        return staffRepository.save(staff);
    }

    public void deleteStaff(Long id) throws UserNotFoundByIdException {
        Staff staff = staffRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundByIdException(id));

        User user = staff.getUser();
        if (user != null) {
            user.setActive(false);
            userRepository.save(user);
            log.info("User with ID {} deactivated", user.getId());
        }

        staffRepository.deleteById(id);
        log.info("Staff with ID {} deleted", id);
    }
}
