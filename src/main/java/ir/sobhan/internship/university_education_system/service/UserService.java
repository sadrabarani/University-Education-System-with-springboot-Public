package ir.sobhan.internship.university_education_system.service;

import ir.sobhan.internship.university_education_system.Dao.InstructorRepository;
import ir.sobhan.internship.university_education_system.Dao.StaffRepository;
import ir.sobhan.internship.university_education_system.Dao.StudentRepository;
import ir.sobhan.internship.university_education_system.Dao.UserRepository;
import ir.sobhan.internship.university_education_system.DtoInput.userDtoInput.UserRegisterInputDto;
import ir.sobhan.internship.university_education_system.model.Student;
import ir.sobhan.internship.university_education_system.model.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j

public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public void registerUser(UserRegisterInputDto dto) {
        if (usernameExists(dto.getUsername())) {
            log.error("Username already exists.");
            return;
        }
        if (phoneExists(dto.getPhoneNumber())) {
            log.error("Phone number already exists.");
        }
        if (nationalIdExists(dto.getNationalId())) {
            log.error("nationalId already exists.");
        }

        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setName(dto.getName());
        user.setPhone(dto.getPhoneNumber());
        user.setNationalId(dto.getNationalId());
        user.setActive(false);

        userRepository.save(user);
    }

    private boolean usernameExists(String username) {
        return userRepository.existsByUsername(username);
    }

    private boolean phoneExists(String phone) {
        return userRepository.existsByPhone(phone);
    }

    private boolean nationalIdExists(String nationalId) {
        return userRepository.existsByNationalId(nationalId);
    }
}
